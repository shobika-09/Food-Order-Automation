package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    By searchBox = By.id("search_auto_complete");

    public void searchBurger() {
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        search.click();
        search.sendKeys(Keys.CONTROL + "a");
        search.sendKeys(Keys.DELETE);
        search.sendKeys("burger");
        search.sendKeys(Keys.ENTER);
    }
}

