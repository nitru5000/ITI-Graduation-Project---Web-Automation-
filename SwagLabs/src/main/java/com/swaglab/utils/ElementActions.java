package com.swaglab.utils;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementActions {
    private ElementActions(){}

    //send keys
    @Step("Sending data: {data} to the element: {locator}")
    public static void  sendData(WebDriver driver, By locator, String data){
        Waits.waitForElementPresent(driver,locator);
        Scrolling.scrollToElement(driver,locator);
        findElement( driver, locator).sendKeys(data);
        LogsUtil.info("Data entered:", data , "in the field: ", locator.toString());
    }
    //click
    @Step("Clicking on the element {locator}")
    public static void clickElement(WebDriver driver, By locator){
        // scroll قبل wait
        Scrolling.scrollToElement(driver, locator);

        // انتظر العنصر يكون clickable وارجع WebElement
        WebElement element = Waits.waitForElementClickable(driver, locator);

        // click على العنصر الصحيح
        element.click();

        LogsUtil.info("Clicked on the element:", locator.toString());
    }

    //get text
    @Step("Getting text from the element: {locator}")
    public static String getText(WebDriver driver, By locator){
        Waits.waitForElementClickable(driver,locator);
        Scrolling.scrollToElement(driver,locator);
        LogsUtil.info("Getting text from the element:", locator.toString());
        return findElement( driver, locator).getText();
    }

    //get input text
    @Step("Getting input text from the text field : {locator}")
    public static String getInputText(WebDriver driver, By locator) {
        LogsUtil.info("Getting input text from the text field :", locator.toString());
        return findElement(driver, locator).getAttribute("value");

    }

    //find element
    @Step("Finding element: {locator}")
    public static WebElement findElement(WebDriver driver, By locator){
        LogsUtil.info("Finding element:", locator.toString());
          return   driver.findElement(locator);
    }
}
