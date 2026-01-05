package com.swaglab.utils;


import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;


public class Scrolling {
    private Scrolling(){}

    @Step("Scrolling to the element: {0}")
    //scroll to element
    public static void scrollToElement (WebDriver driver, By locator){
        //code
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",
                ElementActions.findElement( driver, locator));
    }
}
