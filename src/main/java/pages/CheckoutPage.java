package pages;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    private By genericCheckoutButton = By.xpath("//*[text()='CHECKOUT' or contains(text(),'Checkout')]");

    public void clickCheckoutButton() {
        WebElement button = driver.findElement(genericCheckoutButton);
        button.click();
    }

    //  Fill the shipping address form
    public void fillShippingAddressForm(String firstName, String lastName, String address, String state, String postalCode) {
        driver.findElement(By.id("firstNameInput")).click();
        driver.findElement(By.id("firstNameInput")).sendKeys(firstName);

        driver.findElement(By.id("lastNameInput")).click();
        driver.findElement(By.id("lastNameInput")).sendKeys(lastName);

        driver.findElement(By.id("addressLine1Input")).click();
        driver.findElement(By.id("addressLine1Input")).sendKeys(address);

        driver.findElement(By.id("provinceInput")).click();
        driver.findElement(By.id("provinceInput")).sendKeys(state);

        driver.findElement(By.id("postCodeInput")).click();
        driver.findElement(By.id("postCodeInput")).sendKeys(postalCode);
    }
    
    private By genericSubmitButton = By.xpath("//*[text()='SUBMIT' or contains(text(),'Submit')]");

    public void clickSubmitButton() {
        WebElement button = driver.findElement(genericSubmitButton);
        button.click();
    }
    
 
    public void removeProductFromCartPopup(String productName) {
       
        WebElement cartIcon = driver.findElement(By.id("cart"));
        Actions actions = new Actions(driver);
        actions.moveToElement(cartIcon).perform();

    
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement productRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@id='cart-items']//p[text()='" + productName + "']/ancestor::div[contains(@class, 'float-cart__shelf-item')]")
        ));

        actions.moveToElement(productRow).perform();
        WebElement removeIcon = productRow.findElement(By.xpath(".//div[@class='float-cart__shelf-item']//span[contains(text(),'×')]"));
        removeIcon.click();
    }


}

    







