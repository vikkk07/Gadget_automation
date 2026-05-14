package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.*;

public class Main {

    static WebDriver driver;
    static WebDriverWait wait;
    static JavascriptExecutor js;
    static Actions act;

    // ── Setup Chrome ─────────────────────────────────────────────────────────
    public static void setupDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/146.0.0.0 Safari/537.36");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        driver = new ChromeDriver(options);
        js  = (JavascriptExecutor) driver;
        act = new Actions(driver);
        js.executeScript("Object.defineProperty(navigator, 'webdriver', {get: () => undefined})");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        System.out.println("✔ Browser started");
    }

    // ── Open MakeMyTrip ──────────────────────────────────────────────────────
    public static void openWebsite() {
        driver.get("https://www.makemytrip.com/");
        wait.until(webDriver -> js.executeScript(
                "return document.readyState").equals("complete"));
        System.out.println("✔ MakeMyTrip loaded");
    }

    // ── Close login popup ────────────────────────────────────────────────────
    public static void closeLoginPopup() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(@class,'commonModal__close')]"))).click();
            System.out.println("✔ Login popup closed");
        } catch (Exception e) {
            System.out.println("✔ No login popup displayed");
        }
    }

    // ── Click Cabs tab and select One Way ────────────────────────────────────
    public static void selectCabAndTripType() {
        WebElement cabs = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//nav//li[@data-cy='menu_Cabs']//a/span")));
        js.executeScript("arguments[0].click();", cabs);
        System.out.println("✔ Cabs tab clicked");

        closeLoginPopup();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@data-cy='CabsLandingPage_387']"))).click();
        System.out.println("✔ One Way selected");
    }

    // ── Fill From and To city ────────────────────────────────────────────────
    public static void selectCities() {
        // From — Delhi
        WebElement fromCity = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@id='fromCity']")));
        act.moveToElement(fromCity).click().perform();

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@class='sr_city blackText' and text()='Delhi']"))).click();
        System.out.println("✔ From city: Delhi");

        // To — Manali
        wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//input[@placeholder='To' and contains(@class,'react-autosuggest__input')]")))
                .sendKeys("Manali");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//li//span[contains(text(),'Manali')])[1]"))).click();
        System.out.println("✔ To city: Manali, Himachal Pradesh");
    }

    // ── Select Date: 29 September 2026 ───────────────────────────────────────
    public static void selectDate() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[@for='departure']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'DayPicker-Caption')]")));

        while (true) {
            String monthYear = driver.findElement(
                    By.xpath("//div[contains(@class,'DayPicker-Caption')]/div")).getText();
            if (monthYear.contains("September 2026")) break;
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[@aria-label='Next Month']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'DayPicker-Caption')]")));
        }

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@aria-label='Tue Sep 29 2026' and @aria-disabled='false']"))).click();
        System.out.println("✔ Date selected: 29 September 2026");
    }

    // ── Select Time: 06:30 AM ────────────────────────────────────────────────
    public static void selectTime() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Pickup-Time']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'newTimeSlotHrUl')]")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[@data-cy='HrSlots_81']//span[contains(text(),'06')]"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[@data-cy='MinSlots_83']/span[contains(text(),'30')]"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[@data-cy='MeridianSlots_82']/span[contains(text(),'AM')]"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='APPLY']"))).click();
        System.out.println("✔ Time selected: 06:30 AM");
    }

    // ── Search Cabs ──────────────────────────────────────────────────────────
    public static void searchCabs() {
        WebElement search = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[@data-cy='OutstationOneWayWidget_64']")));
        js.executeScript("arguments[0].click();", search);
        System.out.println("✔ Search clicked");


    }



    // ── Main ─────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        try {
            setupDriver();
            openWebsite();
            closeLoginPopup();
            selectCabAndTripType();
            selectCities();
            selectDate();
            selectTime();
            searchCabs();

        } catch (Exception e) {
            System.out.println("✖ Test failed: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("✔ Browser closed");
        }
    }
}