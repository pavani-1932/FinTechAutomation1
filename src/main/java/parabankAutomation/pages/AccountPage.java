package parabankAutomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class AccountPage {

    WebDriver driver;

    // --- Locators ---
    private By checkingAccount = By.xpath("//a[normalize-space()='16896']"); // Checking
    private By savingsAccount = By.xpath("//a[normalize-space()='18228']"); // Savings
    private By transferTargetAccount = By.xpath("//a[normalize-space()='17784']"); // For transfers
    private By accountDetailsHeader = By.xpath("//h1[normalize-space()='Account Details']");
    private By balanceText = By.xpath("//b[contains(text(),'Balance')]/following-sibling::span");
    private By transactionTable = By.xpath("//table[@id='transactionTable']");
    private By transactionRows = By.xpath("//table[@id='transactionTable']//tr[position()>1]");
    private By goButton = By.xpath("//input[@value='Go']");

    // --- Constructor ---
    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Actions ---
    public void openCheckingAccount() {
        driver.findElement(checkingAccount).click();
    }

    public void openSavingsAccount() {
        driver.findElement(savingsAccount).click();
    }

    public void openTransferTargetAccount() {
        driver.findElement(transferTargetAccount).click();
    }

    public boolean isAccountDetailsDisplayed() {
        try {
            return driver.findElement(accountDetailsHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getDisplayedBalance() {
        try {
            return driver.findElement(balanceText).getText();
        } catch (Exception e) {
            return "N/A";
        }
    }

    public boolean isTransactionTableVisible() {
        try {
            return driver.findElement(transactionTable).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getTransactionCount() {
        return driver.findElements(transactionRows).size();
    }

    // For TC06 – check November text on page
    public boolean hasNovemberTransactions() {
        try {
            String pageText = driver.findElement(By.tagName("body")).getText();
            return pageText.toLowerCase().contains("nov") || pageText.contains("11/");
        } catch (Exception e) {
            return false;
        }
    }
}