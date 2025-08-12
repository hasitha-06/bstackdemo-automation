package tests;

import org.testng.annotations.Test;
import org.testng.Assert;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import pages.ProductPage;
import utils.WebDriverFactory;
import pages.CheckoutPage;

public class CheckoutTest {

    private static final String driver = null;
	@Test
    public void TC_007_fillCheckoutFormAndSubmit() throws InterruptedException {
        WebDriver driver = WebDriverFactory.createDriver();
        driver.manage().window().maximize();
        driver.get("https://bstackdemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginWithValidCredentials();

        ProductPage productPage = new ProductPage(driver);
        productPage.scrollSlightlyToRevealProducts();
        productPage.addIPhone12ToCart();

        Thread.sleep(3000);

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.clickCheckoutButton();
        Thread.sleep(2000);

        checkoutPage.fillShippingAddressForm(
            "Hasitha",         // First Name
            "M",               // Last Name
            "Raichur",         // Address
            "Karnataka",       // State
            "584101"           // Postal Code
        );

        checkoutPage.clickSubmitButton();
        Thread.sleep(3000);

        Thread.sleep(3000);

        driver.quit();
    }
    public class TC_008_RemoveItemFromCart {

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
  
}
