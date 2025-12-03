package parabankAutomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomerSupportPage {

    WebDriver driver;

    // --- Locators ---
    private By contactUsLink = By.xpath("//a[normalize-space()='Contact Us']");
    private By nameField = By.xpath("//input[@id='name']");
    private By emailField = By.xpath("//input[@id='email']");
    private By phoneField = By.xpath("//input[@id='phone']");
    private By messageField = By.xpath("//textarea[@id='message']");
    private By sendButton = By.xpath("//input[@value='Send to Customer Care']");
    private By successMessage = By.xpath("//p[contains(text(),'Thank you')]");
    private By nameRequired = By.xpath("//span[contains(text(),'Name is required')]");
    private By emailRequired = By.xpath("//span[contains(text(),'Email is required')]");
    private By phoneRequired = By.xpath("//span[contains(text(),'Phone is required')]");
    private By messageRequired = By.xpath("//span[contains(text(),'Message is required')]");

    // --- Constructor ---
    public CustomerSupportPage(WebDriver driver) {
        this.driver = driver;
    }

    // --- Actions ---
    public void navigateToContactUs() {
        driver.findElement(contactUsLink).click();
    }

    public boolean isCustomerCareFormDisplayed() {
        try {
            return driver.findElement(sendButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void enterName(String name) {
        driver.findElement(nameField).clear();
        driver.findElement(nameField).sendKeys(name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneField).clear();
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void enterMessage(String message) {
        driver.findElement(messageField).clear();
        driver.findElement(messageField).sendKeys(message);
    }

    public void clickSend() {
        driver.findElement(sendButton).click();
    }

    // --- Validations ---
    public boolean isSuccessMessageDisplayed() {
        try {
            return driver.findElement(successMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessMessageText() {
        try {
            return driver.findElement(successMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isValidationErrorDisplayed() {
        try {
            return driver.findElement(nameRequired).isDisplayed() ||
                   driver.findElement(emailRequired).isDisplayed() ||
                   driver.findElement(phoneRequired).isDisplayed() ||
                   driver.findElement(messageRequired).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
