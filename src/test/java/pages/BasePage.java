package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BasePage {

    public WebDriver driver;
    public WebDriverWait wait;
    public JavascriptExecutor js;
    public Actions act;


    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(30));
        this.js     = (JavascriptExecutor) driver;
        this.act    = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    public void closeLoginPopup() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[contains(@class,'commonModal__close')]"))).click();
            System.out.println("✔ Login popup closed");
        } catch (Exception e) {
            System.out.println("✔ No login popup displayed");
        }
    }
}