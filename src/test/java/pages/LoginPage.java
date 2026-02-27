package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtil;

import java.util.List;

public class LoginPage {
    private final WebDriver driver;
    private final WaitUtil wait;

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By errorMsg = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtil(driver, 10);
    }

    public void open(String baseUrl) {
        driver.get(baseUrl);
        wait.visible(loginBtn);
    }

    public void login(String u, String p) {
        wait.visible(username).clear();
        driver.findElement(username).sendKeys(u);
        wait.visible(password).clear();
        driver.findElement(password).sendKeys(p);
        wait.clickable(loginBtn).click();
    }

    public String getError() {
        List<WebElement> els = driver.findElements(errorMsg);
        return els.isEmpty() ? "" : els.get(0).getText().trim();
    }

    public boolean isAt() {
        return driver.findElements(loginBtn).size() > 0;
    }
}
