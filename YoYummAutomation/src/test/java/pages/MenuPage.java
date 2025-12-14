package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MenuPage {

    WebDriver driver;
    WebDriverWait wait;

    public MenuPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    By doubleCheeseBurger =
        By.xpath("//h6[contains(text(),'Double Cheeseburger King Jr. Meal')]");

    By addToCartBtn =
        By.xpath("//input[@type='submit' and @value='Add to cart']");

    public void addBurgerToCart() {

        wait.until(ExpectedConditions.elementToBeClickable(doubleCheeseBurger)).click();

        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
    }
}
