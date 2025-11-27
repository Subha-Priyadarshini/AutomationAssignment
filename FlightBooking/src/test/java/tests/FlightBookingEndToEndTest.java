package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class FlightBookingEndToEndTest extends BaseTest {

    @Test
    public void fullFlowTest() throws InterruptedException {
        HomePage home = new HomePage(driver);
        home.open();
        home.setRoundTrip();
        home.setCities("Bangalore", "Kolkata");
        home.setPassengers(1,1);
        home.setDates(20,35);
        home.clickSearch();

        // Results
        ResultsPage results = new ResultsPage(driver);
        results.applyNonStopFilter();
        results.selectLowestFareFlights();

        // Review
        ReviewPage review = new ReviewPage(driver);
        review.continueToNext();

        double base = review.captureBaseFare();
        double taxes = review.captureTaxes();
        double totalBefore = review.captureTotalFare();

        // Assert total = base + taxes (+ possible extra)
        Assert.assertTrue(totalBefore >= base + taxes - 1, "Total appears less than components");

        double insurance = review.addInsurance();
        double totalAfterInsurance = review.captureTotalFare();
        Assert.assertEquals(Math.round((totalBefore + insurance)*100.0)/100.0, Math.round(totalAfterInsurance*100.0)/100.0, "Insurance not added in total.");

        double discount = review.applyBestDiscount();
        double totalAfterDiscount = review.captureTotalFare();
        Assert.assertEquals(Math.round((totalAfterInsurance - discount)*100.0)/100.0, Math.round(totalAfterDiscount*100.0)/100.0, "Discount not applied correctly.");

        // Continue to seat selection
        review.continueToNext();
        SeatSelectionPage seats = new SeatSelectionPage(driver);
        seats.selectDepartureWindowSeats();
        seats.selectReturnWindowSeats();
        double seatCharges = seats.getSeatCharges();
        seats.clickContinue();

        // Traveller details
        TravellerPage traveller = new TravellerPage(driver);
        Assert.assertTrue(traveller.isContactSectionVisible(), "Contact section not visible");
        traveller.fillContact("+919900112233", "testuser" + System.currentTimeMillis() + "@example.com");
        traveller.fillTravellers("Test Adult", "Test Child");
        traveller.clickContinue();

        // Payment page verification
        PaymentPage payment = new PaymentPage(driver);
        Assert.assertTrue(payment.isOnPaymentPage(), "Not on payment page");

        double pBase = payment.getBaseFare();
        double pTaxes = payment.getTaxes();
        double pSeats = payment.getSeatCharges();
        double pConv = payment.getConvenienceFee();
        double pGrand = payment.getGrandTotal();

        double sum = pBase + pTaxes + pSeats + pConv;
        // allow small rounding differences
        Assert.assertEquals(Math.round(sum*100.0)/100.0, Math.round(pGrand*100.0)/100.0, "Grand total does not match components");
    }
}
