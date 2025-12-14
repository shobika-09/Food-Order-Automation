package tests;

import base.BaseClass;
import org.testng.annotations.Test;
import pages.*;

public class Flow1_Login_Cuisine_Test extends BaseClass {

    @Test
    public void loginAndAddBurger() {

        LoginPage login = new LoginPage(driver, wait);
        HomePage home = new HomePage(driver, wait);
        SearchResultPage restaurant = new SearchResultPage(driver, wait);
        MenuPage menu = new MenuPage(driver, wait);

        login.login("alexmurphy@dummyid.com", "k1234567");
        home.searchBurger();
        restaurant.selectBurgerKing();
        menu.addBurgerToCart();
    }
}
