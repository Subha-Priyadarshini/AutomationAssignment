package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ResultsPage {
    private WebDriver driver;

    // Best-effort locators; adjust as needed for live site.
    private By nonStopFilter = By.xpath("//label[contains(.,'Non-stop')]/input | //input[@name='nonstop']");
    private By flightBlocks = By.cssSelector("div.flight, .result, .listing");
    private By priceLocator = By.cssSelector(".price, .fare, .listing__price");

    public ResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void applyNonStopFilter() {
        try {
            WebElement chk = WaitUtils.waitForElement(driver, nonStopFilter, 10);
            if (!chk.isSelected()) chk.click();
        } catch (Exception e) {
            // warn but continue
            System.out.println("Non-stop filter not found or clickable. Proceeding without explicit filter.");
        }
    }

    public void selectLowestFareFlights() {
        // Attempt to find flight entries and pick the lowest priced one for outbound and return.
        try {
            WaitUtils.waitForElements(driver, flightBlocks, 10);
            List<WebElement> flights = driver.findElements(flightBlocks);
            List<WebElement> candidates = new ArrayList<>();
            for (WebElement f : flights) {
                // best-effort: check if contains 'Non-stop' text
                String text = f.getText().toLowerCase();
                if (text.contains("non-stop") || text.contains("nonstop")) {
                    candidates.add(f);
                }
            }
            if (candidates.isEmpty()) candidates = flights;

            WebElement cheapest = candidates.stream().min(Comparator.comparingDouble(this::extractPrice)).orElse(null);
            if (cheapest != null) {
                // click the select/book button inside the flight block
                try {
                    WebElement bookBtn = cheapest.findElement(By.xpath(".//button[contains(.,'Book') or contains(.,'Select') or contains(.,'Continue')]"));
                    bookBtn.click();
                } catch (Exception e) {
                    cheapest.click();
                }
            }
        } catch (Exception e) {
            System.out.println("Could not select lowest fare automatically: " + e.getMessage());
        }
    }

    private double extractPrice(WebElement flightBlock) {
        try {
            WebElement p = flightBlock.findElement(priceLocator);
            String priceText = p.getText().replaceAll("[^0-9]", "");
            if (priceText.isEmpty()) return Double.MAX_VALUE;
            return Double.parseDouble(priceText);
        } catch (Exception e) {
            return Double.MAX_VALUE;
        }
    }
}
