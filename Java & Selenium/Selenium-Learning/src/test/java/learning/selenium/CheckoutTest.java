package learning.selenium;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCheckoutInformation() {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Step 2: Add product to cart
        ProductPage productPage = new ProductPage(driver);
        productPage.addBackpackToCart();

        // Step 3: Open cart
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCart();

        // Step 4: Click Checkout
        driver.findElement(
                org.openqa.selenium.By.id("checkout")
        ).click();

        // Step 5: Enter customer information
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterFirstName("Lakshman");
        checkoutPage.enterLastName("Varma");
        checkoutPage.enterPostalCode("500001");

        // Step 6: Continue
        checkoutPage.clickContinue();

        // Step 7: Verify checkout overview
        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                actualUrl.contains("checkout-step-two"),
                "Checkout overview page was not displayed!"
        );

        System.out.println("Checkout information submitted successfully!");
    }
}