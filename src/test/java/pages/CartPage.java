package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.SlugUtil;
import utils.WaitUtil;

import java.util.ArrayList;
import java.util.List;

public class CartPage {
    private final WebDriver driver;
    private final WaitUtil wait;

    private final By title = By.className("title");
    private final By cartItems = By.className("cart_item");
    private final By itemNames = By.className("inventory_item_name");
    private final By checkoutBtn = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public String getTitle() {
        return wait.visible(title).getText().trim();
    }

    public List<String> getItemNames() {
        wait.visible(title);
        List<WebElement> els = driver.findElements(itemNames);
        List<String> out = new ArrayList<>();
        for (WebElement e : els) out.add(e.getText().trim());
        return out;
    }

    public void removeByProductName(String productName) {
        String slug = SlugUtil.toProductSlug(productName);
        By removeBtn = By.id("remove-" + slug);
        wait.clickable(removeBtn).click();
    }

    public void checkout() {
        wait.clickable(checkoutBtn).click();
    }
}
