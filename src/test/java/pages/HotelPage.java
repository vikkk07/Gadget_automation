package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.ArrayList;
import java.util.List;

public class HotelPage extends BasePage {

    public HotelPage(WebDriver driver) {
        super(driver);
    }

    // ── City input — readonly field, click opens autosuggest ─────────────────
    @FindBy(id = "city")
    WebElement cityInput;

    // ── Suggestion — first result in dropdown ────────────────────────────────
    @FindBy(xpath = "(//span[contains(@class,'widgetSpriteNew') and contains(@class,'hw__recentLocationIcon')])[1]")
    WebElement suggestion;

    // ── Check in / out dates ─────────────────────────────────────────────────
    @FindBy(xpath = "//div[contains(@class,'DayPicker-Day') " +
            "and not(contains(@class,'DayPicker-Day--disabled')) " +
            "and .//span[text()='10']]")
    WebElement checkInDate;

    @FindBy(xpath = "//div[@aria-label='Mon May 18 2026' and @aria-disabled='false']")
    WebElement checkoutDate;

    // ── Guests section — label triggers the dropdown ─────────────────────────
//    @FindBy(xpath = "//label[@for='guest']")
//    WebElement roomsGuestsBtn;

    @FindBy(xpath = "//div[@aria-label='Adults counter']//button[contains(@class,'counter__button--increment')]")
    WebElement incAdultBtn;

    @FindBy(xpath = "//div[@aria-label='Adults counter']//span[contains(@class,'counter__value')]")
    WebElement adultCount;

    // ── Enter city ───────────────────────────────────────────────────────────
    public void enterCity(String cityName) {
        // Step 1 — click readonly city field
        wait.until(ExpectedConditions.elementToBeClickable(cityInput)).click();
        System.out.println("✔ City field clicked");

        // Step 2 — wait for autosuggest input to appear dynamically then type
        WebElement cityTextBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Where do you want to stay?' " +
                        "and contains(@class,'react-autosuggest__input')]")));
        cityTextBox.sendKeys(cityName);
        System.out.println("✔ City typed: " + cityName);

        // Step 3 — wait for suggestion and click
        wait.until(ExpectedConditions.elementToBeClickable(suggestion)).click();
        System.out.println("✔ City selected: " + cityName);
    }

    // ── Select dates ─────────────────────────────────────────────────────────
    public void selectCheckInDate() {
        wait.until(ExpectedConditions.elementToBeClickable(checkInDate)).click();
        System.out.println("✔ Check-in date selected");
    }

    public void selectCheckOutDate() {
        wait.until(ExpectedConditions.elementToBeClickable(checkoutDate)).click();
        System.out.println("✔ Check-out date selected");
    }

    // ── Increment adults and return list ─────────────────────────────────────
    public List<Integer> incrementAdults() {
        // Panel already open — scroll to adults counter directly
        WebElement guestPanel = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'rmsGst__body')]")));
        js.executeScript("arguments[0].scrollIntoView(true);", guestPanel);
        System.out.println("✔ Guests section already open");

        // Wait for adults counter
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@aria-label='Adults counter']")));
        System.out.println("✔ Adults counter visible");

        List<Integer> counts = new ArrayList<>();
        while (true) {
            WebElement btn = driver.findElement(
                    By.xpath("//div[@aria-label='Adults counter']//button[contains(@class,'counter__button--increment')]"));
            if (btn.getAttribute("disabled") != null) break;
            btn.click();
            String val = driver.findElement(
                            By.xpath("//div[@aria-label='Adults counter']//span[contains(@class,'counter__value')]"))
                    .getText().trim();
            counts.add(Integer.parseInt(val));
        }
        System.out.println("✔ Adult counts: " + counts);
        return counts;
    }
}