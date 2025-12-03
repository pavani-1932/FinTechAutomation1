package parabankAutomation.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AccountFunctionalitypage {

    WebDriver driver;

    // --- Locators ---
    private By transferFundsLink = By.xpath("//a[normalize-space()='Transfer Funds']");
    private By amountField = By.id("amount");
    private By fromDropdown = By.id("fromAccountId");
    private By toDropdown = By.id("toAccountId");
    private By transferButton = By.xpath("//input[@value='Transfer']");
    private By transferCompleteHeader = By.xpath("//h1[normalize-space()='Transfer Complete!']");
    private By confirmationMessage = By.xpath("//p[contains(text(),'has been transferred')]");

    // --- Constructor ---
    public AccountFunctionalitypage(WebDriver driver) {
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

    public void selectFromAccount(String accountNumber) {
        Select from = new Select(driver.findElement(fromDropdown));
        from.selectByVisibleText(accountNumber.trim().replace(".0", ""));
    }

    public void selectToAccount(String accountNumber) {
        Select to = new Select(driver.findElement(toDropdown));
        to.selectByVisibleText(accountNumber.trim().replace(".0", ""));
    }

    public void clickTransfer() {
        driver.findElement(transferButton).click();
    }

    public boolean isTransferCompleteDisplayed() {
        try {
            return driver.findElement(transferCompleteHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getConfirmationMessage() {
        try {
            return driver.findElement(confirmationMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }
}