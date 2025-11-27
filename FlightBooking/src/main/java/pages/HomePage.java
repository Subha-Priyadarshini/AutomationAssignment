package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.DateUtils;
import utils.WaitUtils;

public class HomePage {
    private WebDriver driver;
    private String url = "https://www.cleartrip.com/flights";

    // NOTE: These locators are best-effort. If Cleartrip changes markup, update them.
    private By roundTripRadio = By.cssSelector("input[value='Round-trip'], input#RoundTrip");
    private By fromInput = By.cssSelector("input[placeholder='Where from?'], input[aria-label='From']");
    private By toInput = By.cssSelector("input[placeholder='Where to?'], input[aria-label='To']");
    private By travellersBtn = By.cssSelector("button[data-testid='passenger-toggle'], .passenger-box");
    private By adultPlus = By.cssSelector("button[aria-label='Add adult'], button[data-action='increase-adults']");
    private By childPlus = By.cssSelector("button[aria-label='Add child'], button[data-action='increase-children']");
    private By departDateInput = By.cssSelector("input[name='departure'], input[data-testid='departure-date-input']");
    private By returnDateInput = By.cssSelector("input[name='return'], input[data-testid='return-date-input']");
    private By searchButton = By.cssSelector("button[type='submit'], button[data-testid='search-button']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(url);
    }

    public void setRoundTrip() {
        try {
            WebElement el = driver.findElement(roundTripRadio);
            if (!el.isSelected()) el.click();
        } catch (Exception e) {
            // ignore - element might not exist as a radio; default is fine
        }
    }

    public void setCities(String from, String to) throws InterruptedException {
        WebElement fromEl = WaitUtils.waitForElement(driver, fromInput, 10);
        fromEl.clear();
        fromEl.sendKeys(from);
        Thread.sleep(1000);
        fromEl.sendKeys(Keys.ENTER);

        WebElement toEl = WaitUtils.waitForElement(driver, toInput, 10);
        toEl.clear();
        toEl.sendKeys(to);
        Thread.sleep(1000);
        toEl.sendKeys(Keys.ENTER);
    }

    public void setPassengers(int adults, int children) throws InterruptedException {
        try {
            driver.findElement(travellersBtn).click();
        } catch (Exception e) {
            // ignore if directly adjustable
        }
        // increase adults (assuming default 1)
        for (int i = 1; i < adults; i++) {
            try { driver.findElement(adultPlus).click(); Thread.sleep(300); } catch (Exception ex) {}
        }
        for (int i = 0; i < children; i++) {
            try { driver.findElement(childPlus).click(); Thread.sleep(300); } catch (Exception ex) {}
        }
        // close travellers panel if needed
        try { driver.findElement(travellersBtn).click(); } catch (Exception ex) {}
    }

    public void setDates(int departOffsetDays, int returnOffsetDays) {
        String depart = DateUtils.getFutureDateString(departOffsetDays);
        String ret = DateUtils.getFutureDateString(returnOffsetDays);

        // Try direct input via JS first
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            if (isElementPresent(departDateInput)) {
                js.executeScript("arguments[0].value = arguments[1];", driver.findElement(departDateInput), depart);
            }
            if (isElementPresent(returnDateInput)) {
                js.executeScript("arguments[0].value = arguments[1];", driver.findElement(returnDateInput), ret);
            }
        } catch (Exception e) {
            // fallback: click inputs and attempt sendKeys
            try {
                WebElement d = driver.findElement(departDateInput);
                d.click();
                d.sendKeys(depart);
            } catch (Exception ex) {}
            try {
                WebElement r = driver.findElement(returnDateInput);
                r.click();
                r.sendKeys(ret);
            } catch (Exception ex) {}
        }
    }

    public void clickSearch() {
        driver.findElement(searchButton).click();
    }

    private boolean isElementPresent(By locator) {
        try {
            return driver.findElements(locator).size() > 0;
        } catch (Exception e) {
            return false;
        }
    }
}
