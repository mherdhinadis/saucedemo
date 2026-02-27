package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtil;

public class CheckoutCompletePage {
    private final WebDriver driver;
    private final WaitUtil wait;

    private final By title = By.className("title");
    private final By completeHeader = By.className("complete-header");
    private final By backHomeBtn = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public String getTitle() {
        return wait.visible(title).getText().trim();
    }

    public String getCompleteHeader() {
        return wait.visible(completeHeader).getText().trim();
    }

    public void backHome() {
        wait.clickable(backHomeBtn).click();
    }
}
