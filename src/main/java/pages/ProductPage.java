package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import java.util.List;

public class ProductPage {
    WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void scrollSlightlyToRevealProducts() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0, 300);");
        try {
            Thread.sleep(3000); // Let products load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void addIPhone12ToCart() {
        List<WebElement> products = driver.findElements(By.cssSelector("div[class*='shelf-item']"));
        Actions actions = new Actions(driver);

        for (WebElement product : products) {
            try {
                String productName = product.findElement(By.cssSelector(".shelf-item__title")).getText();
                if (productName.equalsIgnoreCase("iPhone 12")) {
                    actions.moveToElement(product).perform(); // Hover over the box

                    WebElement addToCartBtn = product.findElement(By.cssSelector("div.shelf-item__buy-btn"));
                    addToCartBtn.click(); // Click "Add to cart" inside same box
                    break;
                }
            } catch (Exception e) {
                System.out.println("Could not click on Add to cart: " + e.getMessage());
            }
        }
    }
    
    public void addFirstThreeItemsToCart() {
        List<WebElement> products = driver.findElements(By.cssSelector("div[class*='shelf-item']"));
        Actions actions = new Actions(driver);

        int count = 0;

        for (WebElement product : products) {
            if (count >= 3) break;

            try {
                actions.moveToElement(product).perform(); 

                WebElement addToCartBtn = product.findElement(By.cssSelector("div.shelf-item__buy-btn"));
                addToCartBtn.click(); 

                count++;

               
                Thread.sleep(3000);
            } catch (Exception e) {
            	System.out.println("Error adding product to cart: " + e.getMessage());
            }
            }
                
        }
        
}

   

