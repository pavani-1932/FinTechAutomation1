package parabankAutomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    WebDriver driver;

    // Locators
    private By usernameField = By.xpath("//input[@name='username']");
    private By passwordField = By.xpath("//input[@name='password']");
    private By loginButton = By.xpath("//input[@value='Log In']");
    private By errorMessage = By.xpath("//p[@class='error']");
    private By accountsOverviewHeader = By.xpath("//h1[normalize-space()='Accounts Overview']");
    private By customerLoginLabel = By.xpath("//h2[normalize-space()='Customer Login']");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterUsername(String Username) {
        WebElement uname = driver.findElement(usernameField);
        uname.clear();
        uname.sendKeys(Username);
    }

    public void enterPassword(String Password) {
        WebElement pwd = driver.findElement(passwordField);
        pwd.clear();
        pwd.sendKeys(Password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isAccountsOverviewDisplayed() {
        try {
            return driver.findElement(accountsOverviewHeader).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPasswordMasked() {
        try {
            String type = driver.findElement(passwordField).getAttribute("type");
            return type.equalsIgnoreCase("password");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLoginPageDisplayed() {
        try {
            return driver.findElement(customerLoginLabel).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
