package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CabBookingPage extends BasePage {

    public CabBookingPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//label[@for='departure']")
    WebElement departurePicker;

    @FindBy(xpath = "//a[@data-cy='OutstationOneWayWidget_64']")
    WebElement searchBtn;

    public void selectDate(String targetMonth, String ariaLabel) {
        wait.until(ExpectedConditions.elementToBeClickable(departurePicker)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'DayPicker-Caption')]")));

        while (true) {
            String monthYear = driver.findElement(
                    By.xpath("//div[contains(@class,'DayPicker-Caption')]/div")).getText();
            if (monthYear.contains(targetMonth)) break;
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//span[@aria-label='Next Month']"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'DayPicker-Caption')]")));
        }

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@aria-label='" + ariaLabel + "' and @aria-disabled='false']"))).click();
        System.out.println("✔ Date selected: " + ariaLabel);
    }

    public void selectTime(String hour, String minute, String shift) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Pickup-Time']"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'newTimeSlotHrUl')]")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[@data-cy='HrSlots_81']//span[contains(text(),'" + hour + "')]"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[@data-cy='MinSlots_83']/span[contains(text(),'" + minute + "')]"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[@data-cy='MeridianSlots_82']/span[contains(text(),'" + shift + "')]"))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='APPLY']"))).click();
        System.out.println("✔ Time selected: " + hour + ":" + minute + " " + shift);
    }

    public void clickSearch() {
        js.executeScript("arguments[0].click();", searchBtn);
        System.out.println("✔ Search clicked");
    }
}