package tests;

import base.BaseClass;
import org.testng.annotations.Test;
import pages.CabBookingPage;
import pages.HomePage;

public class TS01_CabBooking extends BaseClass {

    @Test
    public void bookCab() {
        System.out.println("Starting Cab Booking Test");

        HomePage home = new HomePage(driver);
        CabBookingPage cab = new CabBookingPage(driver);

        home.closeLoginPopup();
        home.clickCabsTab();
        home.selectOneWay();
        home.selectFromCity(config.getProperty("fromCity"));
        home.selectToCity("Manali");

        cab.selectDate(
                config.getProperty("targetMonth"),
                config.getProperty("date"));
        cab.selectTime(
                config.getProperty("hour"),
                config.getProperty("minute"),
                config.getProperty("shift"));
        cab.clickSearch();

        System.out.println("✔ Sprint 1 Complete");
    }
}