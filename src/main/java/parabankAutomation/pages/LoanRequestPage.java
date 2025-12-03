package parabankAutomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoanRequestPage {

    WebDriver driver;

    // --- Locators ---
    private By requestLoanLink = By.xpath("//a[normalize-space()='Request Loan']");
    private By loanAmountField = By.xpath("//input[@id='amount']");
    private By downPaymentField = By.xpath("//input[@id='downPayment']");
    private By applyNowButton = By.xpath("//input[@value='Apply Now']");

    private By loanProcessedHeader = By.xpath("//h1[normalize-space()='Loan Request Processed']");
    private By internalError = By.xpath("//p[contains(text(),'An internal error has occurred and has been logged')]");
    private By exceedingLimitError = By.xpath("//p[contains(text(),'We cannot grant a loan in that amount with your av')]");
    // This locator matches the “Status: Approved/Denied” line that appears in result table
    private By loanStatusValue = By.xpath("//td[normalize-space()='Status:']/following-sibling::td");

    // --- Constructor ---
    public LoanRequestPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Actions ---
    public void navigateToLoanRequest() {
        driver.findElement(requestLoanLink).click();
    }

    public void enterLoanAmount(String amount) {
        driver.findElement(loanAmountField).clear();
        driver.findElement(loanAmountField).sendKeys(amount);
    }

    public void enterDownPayment(String downPayment) {
        driver.findElement(downPaymentField).clear();
        driver.findElement(downPaymentField).sendKeys(downPayment);
    }

    public void clickApplyNow() {
        driver.findElement(applyNowButton).click();
    }

    // --- Validations ---
    public boolean isLoanProcessedDisplayed() {
        try {
            return driver.findElement(loanProcessedHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isInternalErrorDisplayed() {
        try {
            return driver.findElement(internalError).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isExceedingLimitErrorDisplayed() {
        try {
            return driver.findElement(exceedingLimitError).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoanStatusDisplayed() {
        try {
            return driver.findElement(loanStatusValue).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getLoanStatusText() {
        try {
            return driver.findElement(loanStatusValue).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
