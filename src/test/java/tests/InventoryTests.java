package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.List;

public class InventoryTests extends BaseTest {

    @Test
    public void INV_001_productsVisibleAfterLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login(VALID_USER, VALID_PASS);

        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isAt(), "Expected inventory page");
        List<String> names = inv.getAllProductNames();
        Assert.assertTrue(names.size() > 0, "Expected at least one product to be visible");
    }
}
