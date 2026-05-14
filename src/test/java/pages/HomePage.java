package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // ── Cabs ─────────────────────────────────────────────────────────────────
    @FindBy(xpath = "//nav//li[@data-cy='menu_Cabs']//a/span")
    WebElement cabsTab;

    @FindBy(xpath = "//span[@data-cy='CabsLandingPage_387']")
    WebElement oneWay;

    @FindBy(xpath = "//input[@id='fromCity']")
    WebElement fromCity;

    @FindBy(xpath = "//input[@placeholder='To' and contains(@class,'react-autosuggest__input')]")
    WebElement toCity;

    // ── Hotels ────────────────────────────────────────────────────────────────
    @FindBy(xpath = "//nav//li[@data-cy='menu_Hotels']//a/span")
    WebElement hotelsTab;

    // ── Gift Cards ────────────────────────────────────────────────────────────
    @FindBy(xpath = "//span[text()='Gift Cards']")
    WebElement giftCardTab;

    // ── Cabs methods ──────────────────────────────────────────────────────────
    public void clickCabsTab() {
        js.executeScript("arguments[0].click();", cabsTab);
        System.out.println("✔ Cabs tab clicked");
        closeLoginPopup();
    }

    public void selectOneWay() {
        wait.until(ExpectedConditions.elementToBeClickable(oneWay)).click();
        System.out.println("✔ One Way selected");
    }

    public void selectFromCity(String city) {
        act.moveToElement(fromCity).click().perform();
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[@class='sr_city blackText' and text()='" + city + "']"))).click();
        System.out.println("✔ From city: " + city);
    }

    public void selectToCity(String city) {
        wait.until(ExpectedConditions.elementToBeClickable(toCity)).sendKeys(city);
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//li//span[contains(text(),'" + city + "')])[1]"))).click();
        System.out.println("✔ To city: " + city);
    }

    // ── Hotels methods ────────────────────────────────────────────────────────
    public void clickHotels() {
        js.executeScript("arguments[0].click();", hotelsTab);
        System.out.println("✔ Hotels tab clicked");
        closeLoginPopup();
        wait.until(d -> js.executeScript(
                "return document.readyState").equals("complete"));
        System.out.println("✔ Hotels page loaded");
    }

    // ── Gift Card methods ─────────────────────────────────────────────────────
    public void clickGiftCards() {
        wait.until(ExpectedConditions.elementToBeClickable(giftCardTab)).click();
        System.out.println("✔ Gift Cards tab clicked");
    }
}