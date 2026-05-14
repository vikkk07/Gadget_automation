package tests;

import base.BaseClass;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HotelPage;
import pages.HomePage;
import java.util.List;

public class TS03_HotelBooking extends BaseClass {

    @Test
    public void hotelAdultCountTest() {
        System.out.println("═══════ SPRINT 3 — HOTEL BOOKING ═══════");


        HomePage home  = new HomePage(driver);
        HotelPage hotel = new HotelPage(driver);

        home.closeLoginPopup();

        // Click Hotels
        home.clickHotels();

        // Enter city
        hotel.enterCity("Manali");

        // Select check-in date
        hotel.selectCheckInDate();

        // Select check-out date
        hotel.selectCheckOutDate();

        // Increment adults and get list
        List<Integer> adultCounts = hotel.incrementAdults();

        // Print results
        System.out.println("─────────────────────────────────────");
        System.out.println("✔ Adult counts list: " + adultCounts);
        System.out.println("✔ Total options    : " + adultCounts.size());
        System.out.println("─────────────────────────────────────");

        Assert.assertFalse(adultCounts.isEmpty(), "Adult counts list should not be empty");
        System.out.println("✔ Sprint 3 Complete");
    }
}