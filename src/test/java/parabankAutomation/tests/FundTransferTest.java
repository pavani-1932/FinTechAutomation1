package parabankAutomation.tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import parabankAutomation.base.BaseTest;
import parabankAutomation.pages.LoginPage;
import parabankAutomation.pages.FundTransferPage1;
import parabankAutomation.utils.ExcelUtils;
import parabankAutomation.utils.ScreenshotUtil;

public class FundTransferTest extends BaseTest {

    @DataProvider(name = "FundTransferData")
    public Object[][] getFundTransferData() {
        return ExcelUtils.getSheetData("testdata/FundTransferData.XLSX", "Sheet1");
    }

    @Test(dataProvider = "FundTransferData")
    public void verifyFundTransfer(String TestCaseID, String TestScenario, String Email, String Password,
                                   String FromAccount, String ToAccount, String Amount, String ExpectedResult) {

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

            // Step 2: Navigate to Fund Transfer page
            FundTransferPage1 transferPage = new FundTransferPage1(driver);
            transferPage.navigateToTransferFunds();

            // Step 3: Enter transfer details
            if (Amount != null && !Amount.trim().isEmpty()) {
                transferPage.enterAmount(Amount);
            }

            transferPage.selectFromAccount(FromAccount);
            transferPage.selectToAccount(ToAccount);
            transferPage.clickTransfer();
            Thread.sleep(2000);

            // Step 4: Validate expected result
            if (ExpectedResult.toLowerCase().contains("transfer complete")) {
                Assert.assertTrue(transferPage.isTransferSuccessful(),
                        "Expected 'Transfer Complete!' message not found.");
                Reporter.log("Transfer successful for " + TestCaseID + " | Message: Transfer Complete!", true);
            } 
            else if (ExpectedResult.toLowerCase().contains("internal error")) {
                Assert.assertTrue(transferPage.isErrorDisplayed(),
                        "Expected internal error message not displayed.");
                String actualError = transferPage.getErrorMessage();
                Assert.assertTrue(actualError.toLowerCase().contains("internal error"),
                        "Error message mismatch. Actual: " + actualError);
                Reporter.log("Internal error correctly displayed for TC: " + TestCaseID, true);
            } 
            else {
                Reporter.log("Unexpected ExpectedResult format for TC: " + TestCaseID, true);
            }

        } catch (Exception e) {
            String path = ScreenshotUtil.captureScreenshot(driver, TestCaseID);
            Reporter.log("Exception in " + TestCaseID + ": " + e.getMessage(), true);
            Reporter.log("Screenshot: " + path, true);
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}