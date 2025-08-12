// File: src/main/java/pages/CartPage.java
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean clickCrossMarkForIphone12() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            WebElement crossMark = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[text()='iPhone 12']/ancestor::div[contains(@class,'shelf-item')]//div[contains(@class,'shelf-item__del')]")
            ));

            Actions actions = new Actions(driver);
            actions.moveToElement(crossMark).pause(Duration.ofMillis(500)).click().perform();

            return true;
        } catch (Exception e) {
            System.out.println(" Couldn't click cross mark for iPhone 12: " + e.getMessage());
            return false;
        }
    }
}
