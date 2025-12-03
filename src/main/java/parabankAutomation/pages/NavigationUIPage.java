package parabankAutomation.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.*;


public class NavigationUIPage {

    WebDriver driver;
    WebDriverWait wait;

    // --- Top Navigation Links ---
    private By homeLink = By.xpath("//a[normalize-space()='Home']");
    private By accountsOverviewLink = By.xpath("//a[normalize-space()='Accounts Overview']");
    private By transferFundsLink = By.xpath("//a[normalize-space()='Transfer Funds']");
    private By requestLoanLink = By.xpath("//a[normalize-space()='Request Loan']");
    private By contactUsLink = By.xpath("//a[normalize-space()='Contact Us']");
    private By logo = By.xpath("//img[contains(@src,'logo')]");

    // --- Common Buttons ---
    private By transferButton = By.xpath("//input[@value='Transfer']");
    private By applyNowButton = By.xpath("//input[@value='Apply Now']");
    private By sendToCustomerCareButton = By.xpath("//input[@value='Send to Customer Care']");

    public NavigationUIPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    
    // NAVIGATION HELPERS
    
    private void navigate(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
    }

    public void clickHome() {
        navigate(homeLink);
    }

    public void clickAccountsOverview() {
        navigate(accountsOverviewLink);
    }

    public void clickTransferFunds() {
        navigate(transferFundsLink);
    }

    public void clickRequestLoan() {
        navigate(requestLoanLink);
    }

    public void clickContactUs() {
        navigate(contactUsLink);
    }

    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    
    // PAGE VALIDATION
    
    public boolean isPageLoaded(String keyword) {
        try {
            String bodyText = driver.findElement(By.tagName("body")).getText().toLowerCase();
            return bodyText.contains(keyword.toLowerCase());
        } catch (Exception e) {
            System.out.println("Page check failed for keyword: " + keyword);
            return false;
        }
    }

    
    // TC03: Verify Visibility & Clickability of Major Buttons
    
    public boolean verifyMainButtonsAcrossPages() {
        boolean transferVisible = false;
        boolean applyNowVisible = false;
        boolean contactVisible = false;

        try {
            // ---- Transfer Button ----
            navigate(transferFundsLink);
            WebElement transferBtn = wait.until(ExpectedConditions.presenceOfElementLocated(transferButton));
            if (transferBtn.isDisplayed() && transferBtn.isEnabled()) transferVisible = true;

            // ---- Apply Now Button ----
            navigate(requestLoanLink);
            WebElement loanBtn = wait.until(ExpectedConditions.presenceOfElementLocated(applyNowButton));
            if (loanBtn.isDisplayed() && loanBtn.isEnabled()) applyNowVisible = true;

            // ---- Send to Customer Care ----
            navigate(contactUsLink);
            WebElement contactBtn = wait.until(ExpectedConditions.presenceOfElementLocated(sendToCustomerCareButton));
            if (contactBtn.isDisplayed() && contactBtn.isEnabled()) contactVisible = true;

        } catch (Exception e) {
            System.out.println("⚠️ Button verification error: " + e.getMessage());
        }

        return transferVisible && applyNowVisible && contactVisible;
    }

    
    // ✅ TC04: Font Consistency Check
    
    public boolean verifyFontConsistency() {
        try {
            List<WebElement> elements = driver.findElements(
                By.xpath("//p | //h1 | //h2 | //a | //td | //span")
            );
            if (elements.isEmpty()) return false;

            Set<String> acceptableFonts = new HashSet<>(
                Arrays.asList("arial", "helvetica", "tahoma", "verdana", "sans-serif", "open sans")
            );

            int consistentCount = 0, inconsistentCount = 0;

            for (WebElement el : elements) {
                String font = el.getCssValue("font-family").toLowerCase();
                String size = el.getCssValue("font-size").replace("px", "").trim();

                boolean fontOK = acceptableFonts.stream().anyMatch(font::contains);
                boolean sizeOK = Double.parseDouble(size) >= 11 && Double.parseDouble(size) <= 18;

                if (fontOK && sizeOK) consistentCount++;
                else inconsistentCount++;

                if (consistentCount + inconsistentCount > 25) break; // sample only first 25
            }

            double consistencyRate = (double) consistentCount / (consistentCount + inconsistentCount);
            System.out.println("Font Consistency Rate: " + (consistencyRate * 100) + "%");

            return consistencyRate >= 0.8; // 80% relaxed threshold
        } catch (Exception e) {
            System.out.println("Exception in font consistency check: " + e.getMessage());
            return false;
        }
    }

    
    // TC05: Alert or Popup Validation
    
    public boolean verifyAlertPresenceAndText(String expectedText) {
        try {
            WebDriverWait alertWait = new WebDriverWait(driver, Duration.ofSeconds(3));
            alertWait.until(ExpectedConditions.alertIsPresent());
            Alert alert = driver.switchTo().alert();

            String alertText = alert.getText();
            System.out.println("Alert Text: " + alertText);
            alert.accept();

            return alertText.toLowerCase().contains(expectedText.toLowerCase());
        } catch (TimeoutException te) {
            System.out.println("No alert found (ParaBank has no active alerts).");
            return false;
        } catch (Exception e) {
            System.out.println("Error during alert verification: " + e.getMessage());
            return false;
        }
    }
}