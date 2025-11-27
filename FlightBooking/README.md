# FlightBookingAutomation (Selenium + TestNG)

This project is a runnable Maven project skeleton to automate the Cleartrip flights flow described in the assignment.
NOTE: Cleartrip uses dynamic elements; some selectors may need fine-tuning.

## How to run
1. Install JDK 17 and Maven.
2. From project root run:
   mvn test -DskipTests=false

## What is included
- BrowserFactory (WebDriverManager + Chrome)
- Page Objects with best-effort locators
- TestNG test: FlightBookingEndToEndTest
- Utilities: DateUtils, WaitUtils

## Important
- If a locator fails, open the site in browser, inspect element and update the locator in the corresponding Page class.
- Running headless: enable headless option in BrowserFactory if desired.
