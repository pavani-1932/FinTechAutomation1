package parabankAutomation.tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import parabankAutomation.base.BaseTest;
import parabankAutomation.pages.LoginPage;
import parabankAutomation.pages.LoanRequestPage;
import parabankAutomation.utils.ExcelUtils;
import parabankAutomation.utils.ScreenshotUtil;

public class LoanRequestTest extends BaseTest {

    @DataProvider(name = "LoanData")
    public Object[][] getLoanData() {
        return ExcelUtils.getSheetData("testdata/LoanRequestData.XLSX", "Sheet1");
    }

    @Test(dataProvider = "LoanData")
    public void verifyLoanRequest(String TestCaseID, String TestScenario, String Email, String Password,
                                  String LoanAmount, String DownPayment, String ExpectedResult) {

        Reporter.log("====================================================", true);
        Reporter.log("Executing Test Case: " + TestCaseID + " - " + TestScenario, true);
        Reporter.log("User: " + Email, true);

        try {
            // Step 1: Login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername(Email);
            loginPage.enterPassword(Password);
            loginPage.clickLogin();
            Thread.sleep(2000);

            // Step 2: Navigate to Loan Request
            LoanRequestPage loanPage = new LoanRequestPage(driver);
            loanPage.navigateToLoanRequest();
            Thread.sleep(1000);

            // Step 3: Enter details if present
            if (LoanAmount != null && !LoanAmount.trim().isEmpty()) {
                loanPage.enterLoanAmount(LoanAmount);
            }
            if (DownPayment != null && !DownPayment.trim().isEmpty()) {
                loanPage.enterDownPayment(DownPayment);
            }

            loanPage.clickApplyNow();
            Thread.sleep(2000);

            // Step 4: Validate based on Expected Result
            if (ExpectedResult.equalsIgnoreCase("Loan Request Processed")) {
                Assert.assertTrue(loanPage.isLoanProcessedDisplayed(),
                        "Expected 'Loan Request Processed' but it was not displayed.");
                Reporter.log("Loan request processed successfully for TC: " + TestCaseID, true);
            }

            else if (ExpectedResult.toLowerCase().contains("internal error")) {
                Assert.assertTrue(loanPage.isInternalErrorDisplayed(),
                        "Expected internal error message not displayed.");
                Reporter.log("Internal error message displayed correctly for TC: " + TestCaseID, true);
            }

            else if (ExpectedResult.toLowerCase().contains("we cannot grant")) {
                Assert.assertTrue(loanPage.isExceedingLimitErrorDisplayed(),
                        "Exceeding limit error message not displayed.");
                Reporter.log("Correct rejection message displayed for TC: " + TestCaseID, true);
            }

            else if (ExpectedResult.toLowerCase().contains("status")) {
                // Step 4.1: Ensure request processed before status check
                Assert.assertTrue(loanPage.isLoanProcessedDisplayed(),
                        "Loan Request not processed before checking status.");

                // Step 4.2: Check for status cell (Approved/Denied)
                Assert.assertTrue(loanPage.isLoanStatusDisplayed(),
                        "Loan status field not visible after processing.");
                String statusText = loanPage.getLoanStatusText();
                Reporter.log("Loan status displayed: " + statusText, true);

                Assert.assertTrue(statusText.toLowerCase().contains("approved")
                                || statusText.toLowerCase().contains("denied"),
                        "Unexpected loan status value: " + statusText);
            }

            else {
                Reporter.log("Unexpected ExpectedResult value in Excel for TC: " + TestCaseID, true);
            }

        } catch (Exception e) {
            String path = ScreenshotUtil.captureScreenshot(driver, TestCaseID);
            Reporter.log("Exception in " + TestCaseID + ": " + e.getMessage(), true);
            Reporter.log("Screenshot saved at: " + path, true);
            Assert.fail("Test failed due to exception.");
        }
    }
}