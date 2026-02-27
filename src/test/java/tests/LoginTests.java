package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test
    public void LOGIN_001_validLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login(VALID_USER, VALID_PASS);

        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isAt(), "Expected to land on Inventory page after valid login");
        Assert.assertTrue(inv.getTitle().contains("Products"), "Inventory title should contain 'Products'");
    }

    @Test
    public void LOGIN_002_invalidLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login("wrong_user", "wrong_pass");

        String err = lp.getError();
        Assert.assertTrue(err.length() > 0, "Expected an error message for invalid login");
    }

    @Test
    public void LOGIN_003_usernameMandatory() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login("", VALID_PASS);

        String err = lp.getError();
        Assert.assertTrue(err.toLowerCase().contains("username"), "Expected username mandatory error");
    }

    @Test
    public void LOGIN_004_passwordMandatory() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login(VALID_USER, "");

        String err = lp.getError();
        Assert.assertTrue(err.toLowerCase().contains("password"), "Expected password mandatory error");
    }
}
