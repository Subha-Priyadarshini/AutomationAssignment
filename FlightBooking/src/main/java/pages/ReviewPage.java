package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class ReviewPage {
    private WebDriver driver;

    // Placeholder locators
    private By continueBtn = By.xpath("//button[contains(.,'Continue') or contains(.,'Proceed')]");
    private By baseFare = By.xpath("//*[contains(text(),'Base Fare')]/following-sibling::* | //*[contains(@class,'base-fare')]");
    private By taxes = By.xpath("//*[contains(text(),'Taxes') or contains(text(),'Tax')]/following-sibling::* | //*[contains(@class,'taxes')]");
    private By totalFare = By.xpath("//*[contains(text(),'Total') and (contains(text(),'Fare') or contains(text(),'Price'))]/following-sibling::* | //*[contains(@class,'total')]");
    private By addInsuranceBtn = By.xpath("//button[contains(.,'Secure Your Trip') or contains(.,'Travel Protection') or contains(.,'Add Insurance')]");
    private By insurancePrice = By.xpath("//*[contains(text(),'Insurance')]/following-sibling::* | //*[contains(@class,'insurance-price')]");
    private By giftCardSection = By.xpath("//div[contains(.,'Gift') or contains(.,'Discount') or contains(.,'Offers')]");
    private By applyOfferBtn = By.xpath("//button[contains(.,'Apply') or contains(.,'Use')]");
    private By discountAmount = By.xpath("//*[contains(text(),'Discount')]/following-sibling::* | //*[contains(@class,'discount-amount')]");
    private By continueAfterDiscount = continueBtn;

    public ReviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public void continueToNext() {
        try { WaitUtils.waitForElement(driver, continueBtn, 10).click(); } catch (Exception e) {}
    }

    public double captureBaseFare() {
        try {
            WebElement el = WaitUtils.waitForElement(driver, baseFare, 5);
            return parsePrice(el.getText());
        } catch (Exception e) { return 0.0; }
    }

    public double captureTaxes() {
        try {
            WebElement el = WaitUtils.waitForElement(driver, taxes, 5);
            return parsePrice(el.getText());
        } catch (Exception e) { return 0.0; }
    }

    public double captureTotalFare() {
        try {
            WebElement el = WaitUtils.waitForElement(driver, totalFare, 5);
            return parsePrice(el.getText());
        } catch (Exception e) { return 0.0; }
    }

    private double parsePrice(String txt) {
        try {
            String digits = txt.replaceAll("[^0-9]","");
            if (digits.isEmpty()) return 0.0;
            return Double.parseDouble(digits);
        } catch (Exception e) { return 0.0; }
    }

    public double addInsurance() {
        try {
            WaitUtils.waitForElement(driver, addInsuranceBtn, 5).click();
            // read insurance price
            WebElement el = WaitUtils.waitForElement(driver, insurancePrice, 5);
            return parsePrice(el.getText());
        } catch (Exception e) {
            System.out.println("Insurance not found/added: " + e.getMessage());
            return 0.0;
        }
    }

    public double applyBestDiscount() {
        try {
            // Open offers/gift section if present
            WebElement section = WaitUtils.waitForElement(driver, giftCardSection, 5);
            // Attempt to find multiple offers and pick the largest discount. Placeholder implementation.
            try {
                for (WebElement btn : section.findElements(applyOfferBtn)) {
                    btn.click();
                }
            } catch (Exception e) {}
            WebElement d = WaitUtils.waitForElement(driver, discountAmount, 5);
            return parsePrice(d.getText());
        } catch (Exception e) {
            System.out.println("Discount not applied: " + e.getMessage());
            return 0.0;
        }
    }
}
