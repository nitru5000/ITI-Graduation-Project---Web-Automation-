package com.swaglab.utils;

import com.swaglab.driver.DriverManager;
import org.aspectj.util.FileUtil;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;

import static com.swaglab.utils.TimestampUtils.getTimestamp;

public class ScreenshotsUtil {
    public static final String SCREENSHOTS_PATH = "test-outputs/screenshots/";

    private ScreenshotsUtil() {
        super();
    }

    public static void takeScreenshot( String screenshotName) {
        // Implementation for taking screenshot

        try {
            File screenshot  = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);
            File screenshotFile = new File(SCREENSHOTS_PATH + screenshotName + getTimestamp()+ ".png");
            FileUtil.copyFile(screenshot, screenshotFile);
            AllureUtil.attachScreenshotToAllure(screenshotName , screenshotFile.getPath());
        }
        catch (Exception e) {
            LogsUtil.error("Failed to take screenshot: " + e.getMessage());
        }
    }
}
