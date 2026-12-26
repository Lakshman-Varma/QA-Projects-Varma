package learning.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    // Locators
    By productsTitle = By.className("title");
    By shoppingCart = By.className("shopping_cart_link");
    By inventoryContainer = By.id("inventory_container");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Verify Products page
    public boolean isProductsPageDisplayed() {
        return driver.findElement(productsTitle).isDisplayed();
    }

    // Get Products page title
    public String getProductsTitle() {
        return driver.findElement(productsTitle).getText();
    }

    // Get product count
    public int getProductsCount() {
        return driver.findElements(
                By.className("inventory_item")
        ).size();
    }

    // Open Shopping Cart
    public void clickShoppingCart() {
        driver.findElement(shoppingCart).click();
    }
    public void addProductToCart() {
        driver.findElement(
                By.id("add-to-cart-sauce-labs-backpack")
        ).click();
    }
}