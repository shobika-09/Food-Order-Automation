package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    private By cartIcon =
            By.xpath("//a[contains(@class,'header-cart')]");

    public CartPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isItemAdded() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
