package learning.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;
    private By firstName = By.id("first-name");
    private By lastName = By.id("last-name");
    private By postalCode = By.id("postal-code");
    private By continueButton = By.id("continue");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void enterFirstName(String firstNameValue) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName))
                .sendKeys(firstNameValue);
    }
    public void enterLastName(String lastNameValue) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastName))
                .sendKeys(lastNameValue);
    }
    public void enterPostalCode(String postalCodeValue) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(postalCode))
                .sendKeys(postalCodeValue);
    }
    public void clickContinue() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }
}