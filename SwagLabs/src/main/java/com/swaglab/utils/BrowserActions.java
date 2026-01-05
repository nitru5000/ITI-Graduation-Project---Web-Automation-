package com.swaglab.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;

public class BrowserActions {
    private BrowserActions() {
    }

    //Get URL
    @Step("Navigating to URL: {url}")
    public static void navigateToURL(WebDriver driver, String url) {
        driver.get(url);
        LogsUtil.info("Navigate to URL:", url );
    }

    //Get current URL
    @Step("Getting current URL")
    public static String getCurrentURL(WebDriver driver) {
        LogsUtil.info("Current URL:", driver.getCurrentUrl());
        return driver.getCurrentUrl();

    }

    //Get page title
    @Step("Getting page title")
    public static String getPageTitle(WebDriver driver) {
        LogsUtil.info("Page title:", driver.getTitle());
        return driver.getTitle();
    }

    //Refresh page
    @Step("Refreshing the page")
    public static void refreshPage(WebDriver driver) {
        LogsUtil.info("Refreshing page");
        driver.navigate().refresh();
    }

    //close browser
    @Step("Closing the browser")
    public static void closeBrowser(WebDriver driver){
        LogsUtil.info("Closing browser");
        driver.quit();

    }

}
