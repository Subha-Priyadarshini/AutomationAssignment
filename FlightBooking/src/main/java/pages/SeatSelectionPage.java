package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class SeatSelectionPage {
    private WebDriver driver;
    private By continueBtn = By.xpath("//button[contains(.,'Continue') or contains(.,'Proceed')]");
    private By seatMap = By.cssSelector("div.seat-map, .seat-selection, .seatmap");
    private By seat = By.cssSelector("button[role='seat'], .seat, button.seat");
    private By seatPrice = By.xpath("//*[contains(text(),'Seat') and contains(text(),'Price')]/following-sibling::* | //*[contains(@class,'seat-price')]");
    public SeatSelectionPage(WebDriver driver) { this.driver = driver; }

    public void selectDepartureWindowSeats() {
        try {
            WaitUtils.waitForElement(driver, seatMap, 10);
            // Best-effort: pick two seats that contain 'F' or are on the rightmost/leftmost side
            List<WebElement> seats = driver.findElements(seat);
            int picked = 0;
            for (WebElement s : seats) {
                String txt = s.getAttribute("aria-label") != null ? s.getAttribute("aria-label") : s.getText();
                if (txt != null && txt.toUpperCase().contains("F") && s.isEnabled()) {
                    s.click(); picked++; if (picked==2) break;
                }
            }
        } catch (Exception e) {
            System.out.println("Could not select departure window seats: " + e.getMessage());
        }
    }

    public void selectReturnWindowSeats() {
        try {
            WaitUtils.waitForElement(driver, seatMap, 10);
            List<WebElement> seats = driver.findElements(seat);
            int picked = 0;
            for (WebElement s : seats) {
                String txt = s.getAttribute("aria-label") != null ? s.getAttribute("aria-label") : s.getText();
                if (txt != null && txt.toUpperCase().contains("A") && s.isEnabled()) {
                    s.click(); picked++; if (picked==2) break;
                }
            }
        } catch (Exception e) {
            System.out.println("Could not select return window seats: " + e.getMessage());
        }
    }

    public double getSeatCharges() {
        try {
            WebElement el = WaitUtils.waitForElement(driver, seatPrice, 5);
            String txt = el.getText().replaceAll("[^0-9]", "");
            if (txt.isEmpty()) return 0.0;
            return Double.parseDouble(txt);
        } catch (Exception e) {
            return 0.0;
        }
    }

    public void clickContinue() {
        try { WaitUtils.waitForElement(driver, continueBtn, 5).click(); } catch (Exception e) {}
    }
}
