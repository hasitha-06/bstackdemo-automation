package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import utils.WebDriverFactory;

public class LoginTest {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = WebDriverFactory.createDriver();
        driver.get("https://bstackdemo.com/");
    }

    @Test
    public void TC_001_validLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginWithValidCredentials();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("bstackdemo"), " TC_001 failed: Did not stay on expected page");

        System.out.println(" TC_001 passed: Login with valid credentials successful.");
    }

    @Test
    public void TC_002_invalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginWithInvalidUsername("wrong");

        boolean errorShown = loginPage.isInvalidUsernameErrorDisplayed();
        Assert.assertTrue(errorShown, " TC_002 failed: Error message not shown for invalid login");

        System.out.println(" TC_002 passed: Invalid username error displayed.");
    }

    @Test
    public void TC_003_emptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginWithoutCredentials();

        boolean errorDisplayed = loginPage.isInvalidUsernameErrorDisplayed();
        Assert.assertTrue(errorDisplayed, " TC_003 failed: Error message not shown for empty credentials");

        System.out.println(" TC_003 passed: Error message displayed for empty credentials");
    }

    @AfterMethod
    public void tearDown() {
        try {
            Thread.sleep(5000); // Pause to view result
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.quit();
    }
}
