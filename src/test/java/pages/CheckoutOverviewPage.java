package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtil;

public class CheckoutOverviewPage {
    private final WebDriver driver;
    private final WaitUtil wait;

    private final By title = By.className("title");
    private final By finishBtn = By.id("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public String getTitle() {
        return wait.visible(title).getText().trim();
    }

    public void finish() {
        wait.clickable(finishBtn).click();
    }
}
