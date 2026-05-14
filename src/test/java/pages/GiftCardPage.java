package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.Set;

public class GiftCardPage extends BasePage {

    public GiftCardPage(WebDriver driver) {
        super(driver);
    }

    // ── Gift Card tab ────────────────────────────────────────────────────────
    @FindBy(xpath = "//span[text()='Gift Cards']")
    WebElement giftCardTab;

    // ── Wedding Gift Card ────────────────────────────────────────────────────
    @FindBy(xpath = "//h3[text()='Wedding Gift Card']")
    WebElement weddingGiftCard;

    // ── Amount ───────────────────────────────────────────────────────────────
    @FindBy(xpath = "//li[@class='rippleWrapper'][contains(text(),'5,000')]")
    WebElement amount5000;

    // ── Sender details ───────────────────────────────────────────────────────
    @FindBy(name = "senderName")
    WebElement senderName;

    @FindBy(name = "senderMobileNo")
    WebElement senderMobile;

    @FindBy(name = "senderEmailId")
    WebElement senderEmail;

    // ── Buy Now ──────────────────────────────────────────────────────────────
    @FindBy(xpath = "//button[contains(text(),'BUY NOW')]")
    WebElement buyNow;

    // ── Error message ────────────────────────────────────────────────────────
    @FindBy(xpath = "//input[@name='senderEmailId']/parent::div/following-sibling::p")
    WebElement emailError;

    // ── Click Gift Cards tab ─────────────────────────────────────────────────
    public void clickGiftCardTab() {
        WebElement giftTab = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[text()='Gift Cards']")));
        js.executeScript("arguments[0].click();", giftTab);
        System.out.println("✔ Gift Card tab clicked");
    }

    // ── Switch to new window ─────────────────────────────────────────────────
    public void switchToNewWindow() {
        String current = driver.getWindowHandle();
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            if (!handle.equals(current)) {
                driver.switchTo().window(handle);
                System.out.println("✔ Switched to new window: " + handle);
                break;
            }
        }
    }

    // ── Click Wedding Gift Card ──────────────────────────────────────────────
    public void clickWeddingGiftCard() {
        WebElement wedding = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h3[text()='Wedding Gift Card']")));
        js.executeScript("arguments[0].scrollIntoView(true);", wedding);
        js.executeScript("arguments[0].click();", wedding);
        System.out.println("✔ Wedding Gift Card clicked");
    }

    // ── Select amount ────────────────────────────────────────────────────────
    public void selectAmount() {
        wait.until(ExpectedConditions.elementToBeClickable(amount5000)).click();
        System.out.println("✔ Amount selected: ₹5,000");
    }

    // ── Fill sender details with invalid email ───────────────────────────────
    public void fillSenderDetails(String name, String mobile, String email) {
        senderName.sendKeys(name);
        senderMobile.sendKeys(mobile);
        senderEmail.sendKeys(email);
        System.out.println("✔ Sender details filled");
        System.out.println("   Name   : " + name);
        System.out.println("   Mobile : " + mobile);
        System.out.println("   Email  : " + email);
    }

    // ── Click Buy Now ────────────────────────────────────────────────────────
    public void clickBuyNow() {
        wait.until(ExpectedConditions.elementToBeClickable(buyNow)).click();
        System.out.println("✔ BUY NOW clicked");
    }

    // ── Capture error message ────────────────────────────────────────────────
    public String captureErrorMessage() {
        String error = wait.until(ExpectedConditions.visibilityOf(emailError)).getText();
        System.out.println("─────────────────────────────────────");
        System.out.println("✔ Error message captured: " + error);
        System.out.println("─────────────────────────────────────");
        return error;
    }
}