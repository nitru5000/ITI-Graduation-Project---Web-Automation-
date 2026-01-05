package com.swagLabs;

import com.swaglab.driver.DriverManager;
import com.swaglab.listeners.TestNGListener;
import com.swaglab.pages.*;
import com.swaglab.utils.JsonUtil;
import com.swaglab.utils.PropertiesUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

@Listeners(TestNGListener.class)
public class NegativeTestCases {

    JsonUtil testData;
    WebDriver driver;

    @Test
    public void loginWithInvalidUsername() {
        new LoginPage(DriverManager.getDriver())
                .enterUsername(testData.getJsonData("invalid-login.username"))
                .enterPassword(testData.getJsonData("login-credentials.password"))
                .clickLoginButton()
                .assertInvalidUserName();


    }

    @Test(dependsOnMethods = "loginWithInvalidUsername")
    public void loginWithInvalidPassword() {
        new LoginPage(DriverManager.getDriver())
                .refreshLoginPage()
                .enterUsername(testData.getJsonData("login-credentials.username"))
                .enterPassword(testData.getJsonData("invalid-login.password"))
                .clickLoginButton()
                .assertInvalidPassword();
    }

    @Test(dependsOnMethods = "loginWithInvalidPassword")
    public void loginWithEmptyfields () {
        new LoginPage(DriverManager.getDriver())
                .refreshLoginPage()
                .clickLoginButton()
                .assertEmptyFieldsErrorMsg();
    }

    @Test(dependsOnMethods = "loginWithEmptyfields")
    public void finishCheckoutWithEmptyFields () {
        new LoginPage(DriverManager.getDriver())
                .refreshLoginPage()
                .enterUsername(testData.getJsonData("login-credentials.username"))
                .enterPassword(testData.getJsonData("login-credentials.password"))
                .clickLoginButton();
        new HomePage(DriverManager.getDriver())
                .clickCartIcon();
        new CartPage(DriverManager.getDriver())
                .clickCheckoutButton();
        new InformationPage(DriverManager.getDriver())
                .clickContinueButton()
                .assertEmptyFieldsErrorMsg();


    }


    @Test //(dependsOnMethods = "finishCheckoutWithEmptyFields")
    public void finishCheckoutWithEmptyEmptyZipCode () {
       // new LoginPage(DriverManager.getDriver()).navigateToLoginPage();
        new LoginPage(DriverManager.getDriver())
                .enterUsername(testData.getJsonData("login-credentials.username"))
                .enterPassword(testData.getJsonData("login-credentials.password"))
                .clickLoginButton();
        new HomePage(DriverManager.getDriver())
                .clickCartIcon();
        new CartPage(DriverManager.getDriver())
                .clickCheckoutButton().
                fillInformationForm(
                testData.getJsonData("information-form.firstName"),
                testData.getJsonData("information-form.lastName"),"");
        new InformationPage(DriverManager.getDriver())
                .clickContinueButton()
                .assertEmptyZipCodeErrorMsg();


    }









    @BeforeMethod
    public void setUp() {
        PropertiesUtils.loadProperties();
        testData = new JsonUtil("test-data");
        String browserName = PropertiesUtils.getPropertyValue("browserType");
        DriverManager.createInstance(browserName);
        new LoginPage(DriverManager.getDriver()).navigateToLoginPage();
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.getDriver().quit();
    }

    @AfterClass
    public void tearsDown() {
//        BrowserActions.closeBrowser(DriverManager.getDriver());
    }
}
