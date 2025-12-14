package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    By signInBtn = By.xpath("//span[text()='Sign in']");
    By emailField = By.id("username");
    By passwordField = By.id("password");
    By loginBtn = By.xpath("//input[@value='Sign in']");

    public void login(String email, String password) {

        wait.until(ExpectedConditions.elementToBeClickable(signInBtn)).click();

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(emailField));
        emailInput.click();
        emailInput.sendKeys(Keys.CONTROL + "a");
        emailInput.sendKeys(Keys.DELETE);
        emailInput.sendKeys(email);

        WebElement pwd = driver.findElement(passwordField);
        pwd.click();
        pwd.sendKeys(Keys.CONTROL + "a");
        pwd.sendKeys(Keys.DELETE);
        pwd.sendKeys(password);

        driver.findElement(loginBtn).click();
    }
}
