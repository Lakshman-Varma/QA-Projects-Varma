
package learning.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class Demo {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Step 1: Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Step 2: Login
            driver.findElement(By.id("user-name"))
                  .sendKeys("standard_user");

            driver.findElement(By.id("password"))
                  .sendKeys("secret_sauce");

            driver.findElement(By.id("login-button"))
                  .click();

            // Step 3: Locate dropdown
            WebElement dropdown = driver.findElement(
                By.className("product_sort_container")
            );

            Select select = new Select(dropdown);

            // Task 1: Display all dropdown options
            System.out.println("Available Options:");

            List<WebElement> options = select.getOptions();

            for (WebElement option : options) {
                System.out.println(option.getText());
            }

            // Task 2: Select using visible text
            select.selectByVisibleText("Name (Z to A)");

            dropdown = driver.findElement(
                By.className("product_sort_container")
            );
            select = new Select(dropdown);

            System.out.println("\nTask 2: " +
                select.getFirstSelectedOption().getText());

            // Task 3: Select using value
            select.selectByValue("lohi");

            dropdown = driver.findElement(
                By.className("product_sort_container")
            );
            select = new Select(dropdown);

            System.out.println("Task 3: " +
                select.getFirstSelectedOption().getText());

            // Task 4: Select using index
            select.selectByIndex(3);

            dropdown = driver.findElement(
                By.className("product_sort_container")
            );
            select = new Select(dropdown);

            System.out.println("Task 4: " +
                select.getFirstSelectedOption().getText());

        } finally {
            // Close browser
            driver.quit();
        }
    }
}
