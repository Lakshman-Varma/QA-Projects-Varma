
package learning.selenium;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoveFromCartTest extends BaseTest {

    @Test
    public void verifyRemoveProductFromCart() {

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Step 2: Add product
        HomePage homePage = new HomePage(driver);
        homePage.addProductToCart();

        // Step 3: Open cart
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCart();

        // Step 4: Remove product
        cartPage.removeProduct();

        // Step 5: Verify cart is empty
        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Cart is not empty after removing the product!"
        );

        System.out.println("Product removed successfully!");
        System.out.println("Cart is empty!");
    }
}
