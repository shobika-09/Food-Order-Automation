package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultPage {

    WebDriver driver;
    WebDriverWait wait;

    public SearchResultPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    By burgerKing =
        By.xpath("//h6[normalize-space()='Burger King']/ancestor::div[contains(@class,'restaurant-card')]//a");

    public void selectBurgerKing() {
        WebElement restaurant = wait.until(ExpectedConditions.elementToBeClickable(burgerKing));
        restaurant.click();
    }
}
