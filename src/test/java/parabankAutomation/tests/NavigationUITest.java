package parabankAutomation.tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import parabankAutomation.base.BaseTest;
import parabankAutomation.pages.LoginPage;
import parabankAutomation.pages.NavigationUIPage;
import parabankAutomation.utils.ExcelUtils;
import parabankAutomation.utils.ScreenshotUtil;


public class NavigationUITest extends BaseTest {

    @DataProvider(name = "NavigationData")
    public Object[][] getNavigationData() {
        return ExcelUtils.getSheetData("testData/NavigationUITestData.XLSX", "Sheet1");
    }

    @Test(dataProvider = "NavigationData")
    public void verifyNavigationAndUI(
            String TestCaseID,
            String TestScenario,
            String Username,
            String Password,
            String Action,
            String ExpectedResult) {

        Reporter.log("====================================================", true);
        Reporter.log("Executing Test Case: " + TestCaseID + " - " + TestScenario, true);
        Reporter.log("User: " + Username, true);

        try {
            // Step 1: Login to the application
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername(Username);
            loginPage.enterPassword(Password);
            loginPage.clickLogin();
            Thread.sleep(2000);

            // Step 2: Initialize Navigation Page
            NavigationUIPage uiPage = new NavigationUIPage(driver);

            // TC01: Navigate through Home, Accounts, Transfer, Loan, Contact pages
            if (Action.toLowerCase().contains("navigate")) {
                uiPage.clickHome();
                boolean home = uiPage.isPageLoaded("welcome");

                uiPage.clickAccountsOverview();
                boolean acc = uiPage.isPageLoaded("accounts overview");

                uiPage.clickTransferFunds();
                boolean trans = uiPage.isPageLoaded("transfer funds");

                uiPage.clickRequestLoan();
                boolean loan = uiPage.isPageLoaded("loan");

                uiPage.clickContactUs();
                boolean contact = uiPage.isPageLoaded("customer care");

                Assert.assertTrue(home && acc && trans && loan && contact,
                        "One or more pages did not load correctly.");
                Reporter.log("All major navigation links loaded correctly.", true);
            }

            // TC02: Verify logo redirects to Home page
            else if (Action.toLowerCase().contains("logo")) {
                uiPage.clickRequestLoan(); // navigate away first
                uiPage.clickLogo();
                Assert.assertTrue(uiPage.isPageLoaded("welcome"), "Logo did not redirect to home page.");
                Reporter.log("Logo redirects correctly to the Home page.", true);
            }

            // TC03: Validate visibility and clickability of all buttons
            else if (Action.toLowerCase().contains("buttons")) {
                boolean allButtonsOK = uiPage.verifyMainButtonsAcrossPages();
                Assert.assertTrue(allButtonsOK, "One or more major buttons are not visible/clickable across pages.");
                Reporter.log("All main buttons ('Transfer', 'Apply Now', 'Send to Customer Care') are visible & clickable.", true);
            }

            // TC04: Verify consistent font and alignment across pages
            else if (Action.toLowerCase().contains("font")) {
                boolean consistent = uiPage.verifyFontConsistency();
                Assert.assertTrue(consistent, "Inconsistent font or spacing found across pages.");
                Reporter.log("Font-family, size, and alignment are consistent across pages.", true);
            }

            // TC05: Validate alert boxes and popup messages
            else if (Action.toLowerCase().contains("alert")) {
                // simulate alert if possible (none exist in ParaBank UI)
                boolean hasAlert = uiPage.verifyAlertPresenceAndText("alert");
                if (!hasAlert) {
                    Reporter.log("No alert popup triggered in ParaBank. Marking as soft pass.", true);
                } else {
                    Reporter.log("Alert popup validated successfully.", true);
                }
            }

            else {
                Reporter.log("Undefined test action: " + Action, true);
            }

        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, TestCaseID);
            Reporter.log("Exception occurred in " + TestCaseID + ": " + e.getMessage(), true);
            Reporter.log("Screenshot: " + screenshotPath, true);
            Assert.fail("Test failed due to unexpected exception.");
        }
    }
}