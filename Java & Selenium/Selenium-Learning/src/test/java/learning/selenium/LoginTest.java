
package learning.selenium;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.openqa.selenium.By;

public class LoginTest extends BaseTest {

    @Test(priority = 1, groups = {"smoke"})
public void verifyLoginPage() {

    LoginPage loginPage = new LoginPage(driver);

    String actualTitle = loginPage.getPageTitle();

    System.out.println("Page Title: " + actualTitle);

    Assert.assertEquals(actualTitle, "Swag Labs");
}
    @Test (priority = 2, groups = {"regression"})
    public void verifyLoginPageURL() {
        System.out.println(
    "Test: " + Thread.currentThread().getName()
    + " | Thread ID: " + Thread.currentThread().getId()
);

    String actualURL = driver.getCurrentUrl();

    Assert.assertTrue(actualURL.contains("saucedemo.com"));

    System.out.println("URL Validation Passed");
    }
    @Test(priority = 3, groups = {"smoke", "regression"})
public void verifyLoginButton() {

    LoginPage loginPage = new LoginPage(driver);

    boolean isDisplayed = loginPage.isLoginButtonDisplayed();

    Assert.assertTrue(isDisplayed);

    System.out.println("Login Button is Displayed");
}
@Test(priority = 4, groups = {"smoke"})
public void verifyValidLogin() {

    LoginPage loginPage = new LoginPage(driver);

    loginPage.login("standard_user", "secret_sauce");

    Assert.assertTrue(
        driver.getCurrentUrl().contains("inventory.html")
    );

    System.out.println("Login Test Passed");
}
    @Test
    public void verifyHomePageAfterLogin() {

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Login to SauceDemo
        loginPage.login("standard_user", "secret_sauce");

        // Create HomePage object
        HomePage homePage = new HomePage(driver);

        // Verify Products page
        Assert.assertTrue(homePage.isProductsPageDisplayed());

        // Verify page title
        Assert.assertEquals(homePage.getProductsTitle(), "Products");

        // Verify product count
        Assert.assertEquals(homePage.getProductsCount(), 6);

        System.out.println("Home Page verification successful!");
    }

    @Test
    public void verifyAddToCart() {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        ProductPage productPage = new ProductPage(driver);

        productPage.addBackpackToCart();

        Assert.assertEquals(productPage.getCartCount(), "1");

        System.out.println("Product added to cart successfully!");
    }

}
