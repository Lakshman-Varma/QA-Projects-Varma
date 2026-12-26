package learning.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    // Locators
    By backpack = By.id("add-to-cart-sauce-labs-backpack");
    By bikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    By cartBadge = By.className("shopping_cart_badge");

    // Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Add Backpack to cart
    public void addBackpackToCart() {
        driver.findElement(backpack).click();
    }

    // Add Bike Light to cart
    public void addBikeLightToCart() {
        driver.findElement(bikeLight).click();
    }

    // Get cart count
    public String getCartCount() {
        return driver.findElement(cartBadge).getText();
    }
}