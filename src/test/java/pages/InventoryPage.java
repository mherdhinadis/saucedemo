package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.Select;
import utils.SlugUtil;
import utils.WaitUtil;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private final WebDriver driver;
    private final WaitUtil wait;

    private final By title = By.className("title");
    private final By sortDropdown = By.className("product_sort_container");
    private final By productNames = By.className("inventory_item_name");
    private final By productPrices = By.className("inventory_item_price");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");

    // Burger menu
    private final By menuBtn = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public String getTitle() {
        return wait.visible(title).getText().trim();
    }

    public boolean isAt() {
        return driver.getCurrentUrl().contains("inventory") && driver.findElements(sortDropdown).size() > 0;
    }

    public void sortByValue(String value) {
        WebElement dd = wait.visible(sortDropdown);
        new Select(dd).selectByValue(value);
    }

    public List<String> getAllProductNames() {
        List<WebElement> els = driver.findElements(productNames);
        List<String> out = new ArrayList<>();
        for (WebElement e : els) out.add(e.getText().trim());
        return out;
    }

    public List<Double> getAllProductPrices() {
        List<WebElement> els = driver.findElements(productPrices);
        List<Double> out = new ArrayList<>();
        for (WebElement e : els) {
            String t = e.getText().trim().replace("$", "");
            out.add(Double.parseDouble(t));
        }
        return out;
    }

    public void addToCartByProductName(String productName) {
        String slug = SlugUtil.toProductSlug(productName);
        By addBtn = By.id("add-to-cart-" + slug);
        wait.clickable(addBtn).click();
    }

    public void removeFromCartByProductName(String productName) {
        String slug = SlugUtil.toProductSlug(productName);
        By removeBtn = By.id("remove-" + slug);
        wait.clickable(removeBtn).click();
    }

    public void openCart() {
        wait.clickable(cartLink).click();
    }

    public int getCartBadgeCount() {
        List<WebElement> badge = driver.findElements(cartBadge);
        if (badge.isEmpty()) return 0;
        return Integer.parseInt(badge.get(0).getText().trim());
    }

    public void logout() {
        wait.clickable(menuBtn).click();
        wait.clickable(logoutLink).click();
    }
}
