
package learning.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );
    }

    // Locators
    By cartIcon = By.className("shopping_cart_link");
    By cartItem = By.className("inventory_item_name");
    By cartPrice = By.className("inventory_item_price");
    By removeButton = By.id("remove-sauce-labs-backpack");
    By checkoutButton = By.id("checkout");

    // Click cart
    public void clickCart() {
        wait.until(
                ExpectedConditions.elementToBeClickable(cartIcon)
        ).click();
    }

    // Get product name
    public String getProductName() {
        WebElement product = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartItem)
        );

        return product.getText();
    }

    // Get product price
    public String getProductPrice() {
        WebElement price = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartPrice)
        );

        return price.getText();
    }

    // Verify Remove button
    public boolean isRemoveButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(removeButton)
        ).isDisplayed();
    }

    // Verify Checkout button
    public boolean isCheckoutButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(checkoutButton)
        ).isDisplayed();
    }
    public void removeProduct() {
        wait.until(
                ExpectedConditions.elementToBeClickable(removeButton)
        ).click();
    }
    public boolean isCartEmpty() {
        return driver.findElements(cartItem).isEmpty();
    }
}
