package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.BugReportWriter;

public class BaseTest {
    protected WebDriver driver;
    protected final Logger log = LoggerFactory.getLogger(this.getClass());

    // Test config
    public static final String BASE_URL = "https://www.saucedemo.com/";
    public static final String VALID_USER = "standard_user";
    public static final String VALID_PASS = "secret_sauce";

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
        driver = DriverFactory.getDriver();
        BugReportWriter.init();
        log.info("Driver initialized");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if (driver != null) {
                log.info("Closing driver");
            }
        } finally {
            DriverFactory.quitDriver();
        }
    }
}
