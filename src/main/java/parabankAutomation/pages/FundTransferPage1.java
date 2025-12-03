package parabankAutomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class FundTransferPage1 {

    WebDriver driver;

    // --- Locators ---
    private By transferFundsLink = By.xpath("//a[normalize-space()='Transfer Funds']");
    private By amountField = By.xpath("//input[@id='amount']");
    private By fromDropdown = By.xpath("//select[@id='fromAccountId']");
    private By toDropdown = By.xpath("//select[@id='toAccountId']");
    private By transferButton = By.xpath("//input[@value='Transfer']");
    private By transferCompleteHeader = By.xpath("//h1[normalize-space()='Transfer Complete!']");
    private By errorMessage = By.xpath("//p[contains(text(),'An internal error has occurred and has been logged')]");

    // --- Constructor ---
    public FundTransferPage1(WebDriver driver) {
        this.driver = driver;
    }

    // --- Actions ---
    public void navigateToTransferFunds() {
        driver.findElement(transferFundsLink).click();
    }

    public void enterAmount(String amount) {
        driver.findElement(amountField).clear();
        driver.findElement(amountField).sendKeys(amount);
    }

    public void selectFromAccount(String fromAccount) {
        Select from = new Select(driver.findElement(fromDropdown));
        from.selectByVisibleText(fromAccount.trim().replace(".0", ""));
    }

    public void selectToAccount(String toAccount) {
        Select to = new Select(driver.findElement(toDropdown));
        to.selectByVisibleText(toAccount.trim().replace(".0", ""));
    }

    public void clickTransfer() {
        driver.findElement(transferButton).click();
    }

    public boolean isTransferSuccessful() {
        try {
            return driver.findElement(transferCompleteHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            return driver.findElement(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }
}