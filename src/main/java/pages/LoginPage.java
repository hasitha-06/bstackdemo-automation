package pages;

import org.openqa.selenium.By;
import java.time.Duration;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {
    WebDriver driver;
    WebDriverWait wait;

    
    By loginBtnTop = By.id("signin");
    By loginBtn = By.id("login-btn");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void loginWithValidCredentials() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtnTop)).click();

        WebElement usernameInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("react-select-2-input")));
        usernameInput.sendKeys("demouser");
        usernameInput.sendKeys(Keys.ENTER);

        WebElement passwordInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("react-select-3-input")));
        passwordInput.sendKeys("testingisfun99");
        passwordInput.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void loginWithInvalidUsername(String invalidUsername) {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtnTop)).click();

        WebElement usernameInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("react-select-2-input")));
        usernameInput.sendKeys(invalidUsername);
        usernameInput.sendKeys(Keys.ENTER);  // Select "Create 'invalidUsername'"

        WebElement passwordInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("react-select-3-input")));
        passwordInput.sendKeys("testingisfun99");
        passwordInput.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void loginWithoutCredentials() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtnTop)).click();
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click(); // Without entering anything
    }

    public boolean isInvalidUsernameErrorDisplayed() {
        try {
            WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(text(),'Invalid Username')]")
            ));
            return errorElement.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
