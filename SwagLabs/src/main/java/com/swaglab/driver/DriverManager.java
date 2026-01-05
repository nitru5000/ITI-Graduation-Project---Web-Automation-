package com.swaglab.driver;

import com.swaglab.utils.LogsUtil;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    private DriverManager() {
    }

    @Step("Create driver instance on: {browserName}")
    public static WebDriver createInstance(String browserName) {
        WebDriver driver = BrowserFactory.getBrowser(browserName);
        LogsUtil.info("Driver created on: ", browserName);
        driverThreadLocal.set(driver);
        return driverThreadLocal.get();
    }

    @Step("Get driver instance")
    public static WebDriver getDriver() {
        return driverThreadLocal.get();
    }

    @Step("Quit driver instance")
    public static void quitDriver() {
        if (driverThreadLocal.get() != null) {
            driverThreadLocal.get().quit();
            driverThreadLocal.remove();
        }
    }

    // --- New method ---
    @Step("Get current page URL")
    public static String getCurrentUrl() {
        WebDriver driver = getDriver();
        if (driver != null) {
            String url = driver.getCurrentUrl();
            LogsUtil.info("Current URL: ", url);
            return url;
        } else {
            LogsUtil.error("Driver instance is null. Cannot get current URL.");
            return null;
        }
    }
}
