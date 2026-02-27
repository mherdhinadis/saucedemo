package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtil;

import java.util.List;

public class CheckoutInfoPage {
    private final WebDriver driver;
    private final WaitUtil wait;

    private final By title = By.className("title");
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueBtn = By.id("continue");
    private final By errorMsg = By.cssSelector("[data-test='error']");

    public CheckoutInfoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public String getTitle() {
        return wait.visible(title).getText().trim();
    }

    public void fill(String fn, String ln, String pc) {
        wait.visible(firstName).clear();
        driver.findElement(firstName).sendKeys(fn);
        wait.visible(lastName).clear();
        driver.findElement(lastName).sendKeys(ln);
        wait.visible(postalCode).clear();
        driver.findElement(postalCode).sendKeys(pc);
    }

    public void continueNext() {
        wait.clickable(continueBtn).click();
    }

    public String getError() {
        List<WebElement> els = driver.findElements(errorMsg);
        return els.isEmpty() ? "" : els.get(0).getText().trim();
    }
}
