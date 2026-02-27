package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingTests extends BaseTest {

    private InventoryPage loginAndGoInventory() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login(VALID_USER, VALID_PASS);
        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isAt(), "Expected inventory page");
        return inv;
    }

    @Test
    public void SORT_001_nameAToZ() {
        InventoryPage inv = loginAndGoInventory();
        inv.sortByValue("az");

        List<String> actual = inv.getAllProductNames();
        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);

        Assert.assertEquals(actual, expected, "Expected products sorted Name (A to Z)");
    }

    @Test
    public void SORT_002_nameZToA() {
        InventoryPage inv = loginAndGoInventory();
        inv.sortByValue("za");

        List<String> actual = inv.getAllProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());

        Assert.assertEquals(actual, expected, "Expected products sorted Name (Z to A)");
    }

    @Test
    public void SORT_003_priceLowToHigh() {
        InventoryPage inv = loginAndGoInventory();
        inv.sortByValue("lohi");

        List<Double> actual = inv.getAllProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);

        Assert.assertEquals(actual, expected, "Expected products sorted Price (low to high)");
    }

    @Test
    public void SORT_004_priceHighToLow() {
        InventoryPage inv = loginAndGoInventory();
        inv.sortByValue("hilo");

        List<Double> actual = inv.getAllProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());

        Assert.assertEquals(actual, expected, "Expected products sorted Price (high to low)");
    }
}
