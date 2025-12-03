package parabankAutomation.tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import parabankAutomation.base.BaseTest;
import parabankAutomation.pages.LoginPage;
import parabankAutomation.pages.CustomerSupportPage;
import parabankAutomation.utils.ExcelUtils;
import parabankAutomation.utils.ScreenshotUtil;

public class CustomerSupportTest extends BaseTest {

    @DataProvider(name = "SupportData")
    public Object[][] getSupportData() {
        return ExcelUtils.getSheetData("testdata/CustomerSupportData.XLSX", "Sheet1");
    }

    @Test(dataProvider = "SupportData")
    public void verifyCustomerSupport(String TestCaseID, String TestScenario, String Email, String Password,
                                      String Name, String ContactEmail, String Phone, String Message, String ExpectedResult) {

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

            // Step 2: Navigate to Contact Us
            CustomerSupportPage supportPage = new CustomerSupportPage(driver);
            supportPage.navigateToContactUs();
            Thread.sleep(2000);

            // TC01: Verify form opens
            if (ExpectedResult.toLowerCase().contains("form opened")) {
                Assert.assertTrue(supportPage.isCustomerCareFormDisplayed(),
                        "Customer Care form not displayed.");
                Reporter.log("Customer Care form opened successfully.", true);
                return;
            }

            // Fill form only if Name and Email are provided
            if (Name != null && !Name.trim().isEmpty())
                supportPage.enterName(Name);
            if (ContactEmail != null && !ContactEmail.trim().isEmpty())
                supportPage.enterEmail(ContactEmail);
            if (Phone != null && !Phone.trim().isEmpty())
                supportPage.enterPhone(Phone);
            if (Message != null && !Message.trim().isEmpty())
                supportPage.enterMessage(Message);

            // Click Send
            supportPage.clickSend();
            Thread.sleep(2000);

            // TC02 / TC04: Valid submission
            if (ExpectedResult.toLowerCase().contains("thank you")) {
                Assert.assertTrue(supportPage.isSuccessMessageDisplayed(),
                        "Success message not displayed after submission.");
                String successMsg = supportPage.getSuccessMessageText();
                Reporter.log("Form submitted successfully. Message: " + successMsg, true);
                Assert.assertTrue(successMsg.contains("Thank you"),
                        "Expected thank you message not found.");
            }

            // TC03: Empty fields - validation errors
            else if (ExpectedResult.toLowerCase().contains("validation")) {
                Assert.assertTrue(supportPage.isValidationErrorDisplayed(),
                        "Expected validation messages not displayed.");
                Reporter.log("Validation errors displayed correctly for empty fields.", true);
            }

            else {
                Reporter.log("Unexpected ExpectedResult format for TC: " + TestCaseID, true);
            }

        } catch (Exception e) {
            String path = ScreenshotUtil.captureScreenshot(driver, TestCaseID);
            Reporter.log("Exception in " + TestCaseID + ": " + e.getMessage(), true);
            Reporter.log("Screenshot saved at: " + path, true);
            Assert.fail("Test failed due to exception.");
        }
    }
}
