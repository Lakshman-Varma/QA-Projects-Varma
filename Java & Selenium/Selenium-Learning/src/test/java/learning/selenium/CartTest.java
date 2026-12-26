
package learning.selenium;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void verifyCartDetails() {

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Add product to cart
        HomePage homePage = new HomePage(driver);
        homePage.addProductToCart();

        // Navigate to cart
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCart();

        // Verify product name
        String actualProduct = cartPage.getProductName();

        Assert.assertEquals(
                actualProduct,
                "Sauce Labs Backpack"
        );

        // Verify product price
        String actualPrice = cartPage.getProductPrice();

        Assert.assertEquals(actualPrice, "$29.99");

        // Verify Remove button
        Assert.assertTrue(cartPage.isRemoveButtonDisplayed());

        // Verify Checkout button
        Assert.assertTrue(cartPage.isCheckoutButtonDisplayed());

        System.out.println("Cart details verification successful!");
        System.out.println("Product: " + actualProduct);
        System.out.println("Price: " + actualPrice);
    }
}
