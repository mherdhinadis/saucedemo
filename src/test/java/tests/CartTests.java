package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.List;

public class CartTests extends BaseTest {

    private InventoryPage loginAndGoInventory() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login(VALID_USER, VALID_PASS);
        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isAt(), "Expected inventory page");
        return inv;
    }

    @Test
    public void CART_001_addMultipleItemsAndBadgeCorrect() {
        InventoryPage inv = loginAndGoInventory();

        String item1 = "Sauce Labs Backpack";
        String item2 = "Sauce Labs Bike Light";

        inv.addToCartByProductName(item1);
        inv.addToCartByProductName(item2);

        Assert.assertEquals(inv.getCartBadgeCount(), 2, "Badge should show 2 after adding 2 items");

        inv.openCart();
        CartPage cart = new CartPage(driver);
        Assert.assertTrue(cart.getTitle().toLowerCase().contains("your cart"), "Expected cart page title");

        List<String> cartItems = cart.getItemNames();
        Assert.assertTrue(cartItems.contains(item1), "Cart should contain item1");
        Assert.assertTrue(cartItems.contains(item2), "Cart should contain item2");
    }

    @Test
    public void CART_002_removeItemFromCart() {
        InventoryPage inv = loginAndGoInventory();

        String item1 = "Sauce Labs Backpack";
        String item2 = "Sauce Labs Bike Light";

        inv.addToCartByProductName(item1);
        inv.addToCartByProductName(item2);
        inv.openCart();

        CartPage cart = new CartPage(driver);
        cart.removeByProductName(item1);

        List<String> cartItems = cart.getItemNames();
        Assert.assertFalse(cartItems.contains(item1), "Removed item should not be in cart");
        Assert.assertTrue(cartItems.contains(item2), "Remaining item should still be in cart");
    }
}
