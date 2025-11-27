package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class PaymentPage {
    private WebDriver driver;
    private By payHeader = By.xpath("//h1[contains(.,'Pay Securely') or contains(.,'Payment')]");
    private By baseFare = By.xpath("//*[contains(text(),'Base Fare')]/following-sibling::* | //*[contains(@class,'base-fare')]");
    private By taxes = By.xpath("//*[contains(text(),'Taxes')]/following-sibling::* | //*[contains(@class,'taxes')]");
    private By seats = By.xpath("//*[contains(text(),'Seat')]/following-sibling::* | //*[contains(@class,'seat-charge')]");
    private By convenienceFee = By.xpath("//*[contains(text(),'Convenience')]/following-sibling::* | //*[contains(@class,'convenience-fee')]");
    private By grandTotal = By.xpath("//*[contains(text(),'Grand Total')]/following-sibling::* | //*[contains(@class,'grand-total')]");
    public PaymentPage(WebDriver driver) { this.driver = driver; }

    public boolean isOnPaymentPage() {
        try { return WaitUtils.waitForElement(driver, payHeader, 10).isDisplayed(); } catch (Exception e) { return false; }
    }

    public double getBaseFare() { try { return parse(WaitUtils.waitForElement(driver, baseFare, 5).getText()); } catch (Exception e) { return 0.0; } }
    public double getTaxes() { try { return parse(WaitUtils.waitForElement(driver, taxes, 5).getText()); } catch (Exception e) { return 0.0; } }
    public double getSeatCharges() { try { return parse(WaitUtils.waitForElement(driver, seats, 5).getText()); } catch (Exception e) { return 0.0; } }
    public double getConvenienceFee() { try { return parse(WaitUtils.waitForElement(driver, convenienceFee, 5).getText()); } catch (Exception e) { return 0.0; } }
    public double getGrandTotal() { try { return parse(WaitUtils.waitForElement(driver, grandTotal, 5).getText()); } catch (Exception e) { return 0.0; } }

    private double parse(String t) {
        try { String digits = t.replaceAll("[^0-9]", ""); if (digits.isEmpty()) return 0.0; return Double.parseDouble(digits); } catch (Exception e) { return 0.0; }
    }
}
