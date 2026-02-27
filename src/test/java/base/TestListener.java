package base;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.WebDriver;
import utils.ScreenshotUtil;
import utils.BugReportWriter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TestListener implements ITestListener {
    private final Logger log = LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        WebDriver driver = DriverFactory.getDriver();
        String screenshotPath = ScreenshotUtil.takeScreenshot(driver, result.getName());
        BugReportWriter.appendFailure(result, screenshotPath);
        log.error("Test failed: {} | Screenshot: {}", result.getName(), screenshotPath, result.getThrowable());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log.info("Test passed: {}", result.getName());
    }
}
