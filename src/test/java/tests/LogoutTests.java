package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LogoutTests extends BaseTest {

    @Test
    public void LOGOUT_001_logoutAndNoInventoryAccessWithoutLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login(VALID_USER, VALID_PASS);

        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isAt(), "Expected inventory page");

        inv.logout();

        // Try direct access without login
        driver.get(BASE_URL + "inventory.html");

        LoginPage lp2 = new LoginPage(driver);
        // In many cases SauceDemo redirects back to login. We validate we see the login button.
        Assert.assertTrue(lp2.isAt(), "Expected to be forced back to login when accessing inventory without session");
    }
}
