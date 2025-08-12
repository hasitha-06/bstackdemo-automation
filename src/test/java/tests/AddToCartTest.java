package tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import utils.WebDriverFactory;


public class AddToCartTest {
    WebDriver driver;
    

    @BeforeMethod
    public void setUp() {
        driver = WebDriverFactory.createDriver();
        driver.manage().window().maximize();
        driver.get("https://bstackdemo.com/");
    }

    @Test
    public void TC_004_addIPhone12ToCartWithoutLogin() {
        ProductPage productPage = new ProductPage(driver);
        productPage.scrollSlightlyToRevealProducts();
        productPage.addIPhone12ToCart();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    
  
    }
    
    @Test
    public void TC_005_addFirstThreeItemsToCart() {
        ProductPage productPage = new ProductPage(driver);
        productPage.scrollSlightlyToRevealProducts();
        productPage.addFirstThreeItemsToCart();
        
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    public class TC_006_RemoveItemFromCart {

        @Test
        public void removeIphone12FromCartWithoutLogin() throws InterruptedException {
            WebDriver driver = WebDriverFactory.createDriver();
            driver.get("https://bstackdemo.com/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            Actions actions = new Actions(driver);

        
            ProductPage productPage = new ProductPage(driver);
            productPage.scrollSlightlyToRevealProducts();
            productPage.addIPhone12ToCart();
            System.out.println(" iPhone 12 added to cart");

            Thread.sleep(2000);

            WebElement removeIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='float-cart__content']//p[text()='iPhone 12']/ancestor::div[contains(@class,'shelf-item')]//div[contains(@class,'shelf-item__del')]")
            ));
            actions.moveToElement(removeIcon).pause(Duration.ofMillis(300)).click().perform();
            System.out.println(" Clicked cross mark on iPhone 12 in Bag");

            Thread.sleep(3000);
            boolean isStillPresent = driver.findElements(
                    By.xpath("//div[@class='float-cart__content']//p[text()='iPhone 12']")
            ).size() > 0;
            Assert.assertFalse(isStillPresent, " iPhone 12 still present in cart!");
            System.out.println(" iPhone 12 removed from cart successfully.");

            driver.quit();
        }
    }
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
