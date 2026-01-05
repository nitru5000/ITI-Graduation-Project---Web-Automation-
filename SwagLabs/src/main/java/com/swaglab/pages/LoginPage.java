package com.swaglab.pages;

import com.swaglab.utils.BrowserActions;
import com.swaglab.utils.CustomSoftAssertion;
import com.swaglab.utils.ElementActions;
import com.swaglab.utils.Validation;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.swaglab.utils.PropertiesUtils.getPropertyValue;


public class LoginPage {

    //Variable
    private final WebDriver driver;
    // Locators
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");



    //constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }
    @Step("Navigate to login page")
    //Navigation to the login page
    public LoginPage navigateToLoginPage() {
        BrowserActions.navigateToURL(driver, "https://www.saucedemo.com/");
        return this;
    }

    //Actions
    @Step("Enter username: {0}")
    public LoginPage enterUsername(String username) {
        ElementActions.sendData(driver, this.username, username);
        return this;
    }
    @Step("Enter password: {0}")
    public LoginPage enterPassword(String password) {
        ElementActions.sendData(driver, this.password, password);
        return this;
    }
    @Step("Click login button")
    public LoginPage clickLoginButton() {
        ElementActions.clickElement(driver, loginButton);
        return this;
    }
    @Step("Get Error message")
    public String getErrorMessage() {
        return ElementActions.getText(driver, errorMessage);
    }

    @Step("refresh the login page")
    public LoginPage refreshLoginPage() {
        BrowserActions.refreshPage(driver);
        return this;
    }

    //Validation Methods

    //Soft Assertions
    @Step("Assert login page URL")
    public  LoginPage assertLoginPageURL() {
        CustomSoftAssertion.softAssertion.assertEquals(BrowserActions.getCurrentURL(driver) , getPropertyValue("homeURL"), "Page URL  is not as expected");
        return this;
    }
    @Step("Assert login page title")
    public LoginPage assertLoginPageTitle() {
        CustomSoftAssertion.softAssertion.assertEquals(BrowserActions.getPageTitle(driver) , getPropertyValue("appTitle") , "Page Title is not as expected");
        return this;
    }
    @Step("Assert Successful login")
    public LoginPage assertSuccessfulLogin() {
        Validation.validatePageURL(driver , getPropertyValue("homeURL"));
        return this;
    }
    @Step("Assert Invalid UserName")
    public LoginPage assertInvalidUserName() {
        Validation.validateEquals(getErrorMessage() , getPropertyValue("errorMSG"), "Error message is no as expected");
        return this;
    }

    @Step("Assert Invalid Password")
    public LoginPage assertInvalidPassword() {
        Validation.validateEquals(getErrorMessage() , getPropertyValue("errorMSG"), "Error message is no as expected");
        return this;
    }

    @Step("Assert Empty Credentials Error Message")
    public LoginPage assertEmptyFieldsErrorMsg() {
        Validation.validateEquals(getErrorMessage(), getPropertyValue("emptyfieldErrorMsg"), "Error message is no as expected");
        return this;
    }


}
