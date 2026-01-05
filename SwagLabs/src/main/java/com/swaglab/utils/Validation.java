package com.swaglab.utils;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Validation {


    private Validation(){
        //private constructor
    }
    @Step("Validate True")
    //Validate True
    public static void validateTrue(boolean condition, String expected){
        Assert.assertTrue( condition , expected);
    }
    @Step("Validate False")
    // Validate False
    public static void validateFalse(boolean condition, String expected){
        Assert.assertFalse( condition , expected);
    }
    @Step("Validate Equals")
    // Validate Equals
    public static void validateEquals(String actual, String expected, String message){
        Assert.assertEquals( actual , expected, message);
    }
    @Step("Validate Not Equals")
    // Validate Not Equals
    public static void validateNotEquals(String actual, String expected, String message){
        Assert.assertNotEquals( actual , expected, message);
    }
    @Step("Validate page URL: {expected}")
    // Validate Page URL
    public static void validatePageURL(WebDriver driver, String expected){
        Assert.assertEquals( BrowserActions.getCurrentURL(driver) , expected);
    }
    @Step("Validate page title: {expected}")
    // Validate Page Title
    public static void validatePageTitle(WebDriver driver, String expected){
        Assert.assertEquals( BrowserActions.getPageTitle(driver) , expected);
    }





}
