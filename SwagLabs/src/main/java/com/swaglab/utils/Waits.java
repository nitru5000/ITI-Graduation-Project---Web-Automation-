package com.swaglab.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
public class Waits {
    private Waits() {}

    public static WebElement waitForElementPresent(WebDriver driver, By locator){
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(locator));
    }

    public static WebElement waitForElementVisible(WebDriver driver, By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }


    public static WebElement waitForElementClickable(WebDriver driver, By locator){
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> {
                    WebElement element = d.findElement(locator);
                    return (element.isDisplayed() && element.isEnabled()) ? element : null;
                });
    }
}
