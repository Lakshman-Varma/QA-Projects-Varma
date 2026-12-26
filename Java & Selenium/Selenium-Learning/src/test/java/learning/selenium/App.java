
package learning.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class App {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

            driver.manage().window().maximize();

            // Open Site
            driver.get("https://dequeuniversity.com/demo/");

            driver.findElement(By.linkText("Awesome Recipes Demo Page (with intentional accessibility errors)"))
            .click();
           WebElement el = driver.findElement(By.xpath("//img[contains(@src, '/pencil.e81f7a41.png')]"));
((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
el.click();

        WebElement buttonElement = driver.findElement(By.xpath("//button[@type='submit']"));
        buttonElement.click();

        driver.findElement(By.xpath("//span[contains(@class, 'BracketRight')]")).click();
        WebElement buttonElement1 = driver.findElement(By.xpath("//button[@type='submit']"));
        buttonElement1.click();
        driver.findElement(By.xpath("//div[contains(@class, 'Stat__label')]")).click();
        System.out.println("Element found successfully! - Recipe DashBoard");

    }

}
