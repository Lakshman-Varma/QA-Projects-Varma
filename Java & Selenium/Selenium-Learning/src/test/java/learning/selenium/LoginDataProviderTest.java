
package learning.selenium;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginDataProviderTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {

        return new Object[][] {
            {"standard_user", "secret_sauce", true},
            {"locked_out_user", "secret_sauce", false},
            {"invalid_user", "wrong_password", false}
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLogin(String username, String password,
                            boolean expectedSuccess) {

        driver.findElement(By.id("user-name")).sendKeys(username);

        driver.findElement(By.id("password")).sendKeys(password);

        driver.findElement(By.id("login-button")).click();

        if (expectedSuccess) {

            Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Expected successful login for " + username
            );

            System.out.println("Login successful: " + username);

        } else {

            boolean errorDisplayed = driver.findElement(
                By.cssSelector("h3[data-test='error']")
            ).isDisplayed();

            Assert.assertTrue(
                errorDisplayed,
                "Expected login error for " + username
            );

            System.out.println("Login failed as expected: " + username);
        }
    }
}
