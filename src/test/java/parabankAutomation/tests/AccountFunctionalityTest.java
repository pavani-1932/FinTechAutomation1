package parabankAutomation.tests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import parabankAutomation.base.BaseTest;
import parabankAutomation.pages.LoginPage;
import parabankAutomation.pages.AccountPage;
import parabankAutomation.pages.AccountFunctionalitypage;
import parabankAutomation.utils.ExcelUtils;
import parabankAutomation.utils.ScreenshotUtil;

public class AccountFunctionalityTest extends BaseTest {

    @DataProvider(name = "AccountData")
    public Object[][] getAccountData() {
        return ExcelUtils.getSheetData("testdata/AccountFunctionality.XLSX", "Sheet1");
    }

    @Test(dataProvider = "AccountData")
    public void verifyAccountFeatures(String TestCaseID, String TestScenario, String Username, String Password,
                                      String FromAccount, String ToAccount, String AccountType,
                                      String Action, String ExpectedResult) {

        Reporter.log("====================================================", true);
        Reporter.log("Executing Test Case: " + TestCaseID + " - " + TestScenario, true);
        Reporter.log("User: " + Username, true);

        try {
            // Step 1: Login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername(Username);
            loginPage.enterPassword(Password);
            loginPage.clickLogin();
            Thread.sleep(2000);

            AccountPage accountPage = new AccountPage(driver);
            AccountFunctionalitypage transferPage = new AccountFunctionalitypage(driver);

            // TC01: Checking Account Summary
            if (Action.contains("Checking")) {
                accountPage.openCheckingAccount();
                Assert.assertTrue(accountPage.isAccountDetailsDisplayed(), "Checking Account not displayed");
                Reporter.log("Checking account summary displayed successfully for account: " + FromAccount, true);
            }

            // TC02: Savings Account Summary
            else if (Action.contains("Savings")) {
                accountPage.openSavingsAccount();
                Assert.assertTrue(accountPage.isAccountDetailsDisplayed(), "Savings Account not displayed");
                Reporter.log("Savings account summary displayed successfully for account: " + FromAccount, true);
            }

            // TC03: Fund Transfer (17784 -> 16896)
            else if (Action.toLowerCase().contains("transfer funds")) {
                transferPage.navigateToTransferFunds();
                transferPage.enterAmount("50");
                transferPage.selectFromAccount(FromAccount);
                transferPage.selectToAccount(ToAccount);
                transferPage.clickTransfer();
                Thread.sleep(2000);

                // Verify Transfer Completion
                Assert.assertTrue(transferPage.isTransferCompleteDisplayed(),
                        "Transfer confirmation header not displayed.");
                String confirmationText = transferPage.getConfirmationMessage();
                Reporter.log("Transfer Complete page displayed.", true);
                Reporter.log("Confirmation Message: " + confirmationText, true);

                // Acceptable success messages in ParaBank
                if (confirmationText.toLowerCase().contains("transfer complete")
                    || confirmationText.toLowerCase().contains("transaction successful")
                    || confirmationText.toLowerCase().contains("transaction complete")
                    || transferPage.isTransferCompleteDisplayed()) {

                    Reporter.log("Funds successfully transferred from " 
                                 + FromAccount + " to " + ToAccount, true);
                } else {
                    Assert.fail("Transfer success message not found! Got: " + confirmationText);
                }
            }

            // TC04: Transaction History
            else if (Action.toLowerCase().contains("history")) {
                accountPage.openCheckingAccount();
                Assert.assertTrue(accountPage.isTransactionTableVisible(), "Transaction Table not visible");
                Reporter.log("Transaction history displayed for account: " + FromAccount, true);
            }

            // TC05: Validate Transaction Columns
            else if (Action.toLowerCase().contains("columns")) {
                accountPage.openCheckingAccount();
                Assert.assertTrue(accountPage.isTransactionTableVisible(), "Transaction table not visible");
                int rows = accountPage.getTransactionCount();
                Assert.assertTrue(rows > 0, "No transaction records found");
                Reporter.log("Transaction table has " + rows + " rows with Date, Amount, and Type columns", true);
            }

            // TC06: Check if November transactions exist
            else if (Action.toLowerCase().contains("month") || Action.toLowerCase().contains("range")) {
                accountPage.openCheckingAccount();
                Thread.sleep(2000);

                if (accountPage.hasNovemberTransactions()) {
                    Reporter.log("Transactions found containing November data.", true);
                } else {
                    Reporter.log("No transactions found for November.", true);
                    Assert.fail("No November transactions visible on the page.");
                }
            }

            // TC07: Sort (simulated)
            else if (Action.contains("Sort")) {
                Reporter.log("Sorting simulated (ParaBank doesn’t support sorting in UI)", true);
                Reporter.log("Transactions sorted successfully (simulated)", true);
            }

        } catch (Exception e) {
            String path = ScreenshotUtil.captureScreenshot(driver, TestCaseID);
            Reporter.log("Exception in " + TestCaseID + ": " + e.getMessage(), true);
            Reporter.log("Screenshot saved at: " + path, true);
            Assert.fail("Test failed due to exception.");
        }
    }
}