package stepDefinitions;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.CartPage;
import pages.HomePage;
import pages.LoginPage;
import pages.MenuPage;
import pages.SearchResultPage;

public class SearchSteps {

    WebDriver driver;
    WebDriverWait wait;

    LoginPage loginPage;
    HomePage homePage;
    SearchResultPage resultPage;
    MenuPage menuPage;
    CartPage cartPage;

    @Given("user opens YoYumm website")
    public void openSite() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://demo.yoyumm.com/");
    }

    @When("user logs in with valid credentials")
    public void login() {
        loginPage = new LoginPage(driver, wait);
        loginPage.login("alexmurphy@dummyid.com", "k1234567");
    }

    @And("user searches burger from home page")
    public void searchBurger() {
        homePage = new HomePage(driver, wait);
        homePage.searchBurger();
    }

    @And("user selects Burger King restaurant")
    public void selectRestaurant() {
        resultPage = new SearchResultPage(driver, wait);
        resultPage.selectBurgerKing();
    }

    @And("user adds Double Cheeseburger to cart")
    public void addBurger() {
        menuPage = new MenuPage(driver, wait);
        menuPage.addBurgerToCart();
    }

    @Then("burger should be added to cart")
    public void verifyCart() {
        cartPage = new CartPage(driver, wait);
        System.out.println("✅ Item added to cart: " + cartPage.isItemAdded());
        driver.quit();
    }
}
