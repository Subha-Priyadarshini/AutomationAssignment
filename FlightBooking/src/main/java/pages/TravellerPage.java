package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.DateUtils;
import utils.WaitUtils;

public class TravellerPage {
    private WebDriver driver;
    private By contactSection = By.xpath("//h2[contains(.,'Contact')]|//div[contains(@class,'contact-details')]");
    private By phoneInput = By.cssSelector("input[type='tel'], input[name*='phone']");
    private By emailInput = By.cssSelector("input[type='email'], input[name*='email']");
    private By continueBtn = By.xpath("//button[contains(.,'Continue') or contains(.,'Proceed')]");
    // Traveller fields - placeholders
    private By adultName = By.cssSelector("input[name*='adult-name'], input.adult-name");
    private By childName = By.cssSelector("input[name*='child-name'], input.child-name");
    private By childDob = By.cssSelector("input[name*='child-dob'], input.child-dob");

    public TravellerPage(WebDriver driver) { this.driver = driver; }

    public boolean isContactSectionVisible() {
        try {
            return WaitUtils.waitForElement(driver, contactSection, 5).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void fillContact(String phone, String email) {
        try {
            WaitUtils.waitForElement(driver, phoneInput, 5).sendKeys(phone);
        } catch (Exception e) {}
        try { WaitUtils.waitForElement(driver, emailInput, 5).sendKeys(email); } catch (Exception e) {}
    }

    public void fillTravellers(String adultFullName, String childFullName) {
        try { WaitUtils.waitForElement(driver, adultName, 5).sendKeys(adultFullName); } catch (Exception e) {}
        try { WaitUtils.waitForElement(driver, childName, 5).sendKeys(childFullName); } catch (Exception e) {}
        try { WaitUtils.waitForElement(driver, childDob, 5).sendKeys(DateUtils.getChildDOB_12yrs1month()); } catch (Exception e) {}
    }

    public void clickContinue() {
        try { WaitUtils.waitForElement(driver, continueBtn, 5).click(); } catch (Exception e) {}
    }
}
