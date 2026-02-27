package utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String testName) {
        try {
            if (driver == null) return "NO_DRIVER";
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String destPath = "reports/screenshots/" + sanitize(testName) + "_" + System.currentTimeMillis() + ".png";
            FileUtils.copyFile(src, new File(destPath));
            return destPath;
        } catch (Exception e) {
            return "FAILED_TO_CAPTURE_SCREENSHOT: " + e.getMessage();
        }
    }

    private static String sanitize(String s) {
        return s.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
