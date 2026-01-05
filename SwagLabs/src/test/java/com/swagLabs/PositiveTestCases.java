package com.swagLabs;

import com.swaglab.driver.DriverManager;
import com.swaglab.listeners.TestNGListener;
import com.swaglab.pages.*;
import com.swaglab.utils.BrowserActions;
import com.swaglab.utils.JsonUtil;
import com.swaglab.utils.PropertiesUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

@Listeners(TestNGListener.class)
public class PositiveTestCases {

    JsonUtil testData;
    WebDriver driver;

    //tests

    @Test
    public void successfulLogin() {
        new LoginPage(DriverManager.getDriver())
                .enterUsername(testData.getJsonData("login-credentials.username"))
                .enterPassword(testData.getJsonData("login-credentials.password"))
                .clickLoginButton()
                .assertSuccessfulLogin();

    }


    @Test(dependsOnMethods = "successfulLogin")
    public void addingProductToCart() {
        new HomePage(DriverManager.getDriver()).addSpecificProductToCart(testData.getJsonData("product-names.item1.name"))
                .assertProductAddedToCart(testData.getJsonData("product-names.item1.name"));
    }


    @Test(dependsOnMethods = "addingProductToCart")
    public void checkoutProduct() {
        new HomePage(DriverManager.getDriver()).clickCartIcon()
                .assertProductDetails(testData.getJsonData("product-names.item1.name"),
                        testData.getJsonData("product-names.item1.price"));

    }

    @Test(dependsOnMethods = "checkoutProduct")
    public void fillInformationForm() {
        new CartPage(DriverManager.getDriver()).clickCheckoutButton()
                .fillInformationForm(
                        testData.getJsonData("information-form.firstName"),
                        testData.getJsonData("information-form.lastName"),
                        testData.getJsonData("information-form.postalCode"))
                .assertInformationPage(
                        testData.getJsonData("information-form.firstName"),
                        testData.getJsonData("information-form.lastName"),
                        testData.getJsonData("information-form.postalCode"));
    }

    @Test(dependsOnMethods = "fillInformationForm")
    public void finishCheckout() {
        new InformationPage(DriverManager.getDriver()).clickContinueButton()
                .assertContinueButtonClicked();

    }

    @Test(dependsOnMethods = "finishCheckout")
    public void confirmOrderCompletion() {
        new OverviewPage(DriverManager.getDriver()).clickFinishButton()
                .assertConfirmationMessage(testData.getJsonData("confirmation-message"));
    }


    //configurations
    @BeforeClass
    public void beforeClass() {
        //code
        PropertiesUtils.loadProperties();
        testData = new JsonUtil("test-data");
        String browserName = PropertiesUtils.getPropertyValue("browserType");
        DriverManager.createInstance(browserName);
        new LoginPage(DriverManager.getDriver()).navigateToLoginPage();
    }

    @AfterClass
    public void tearDown() {
        BrowserActions.closeBrowser(DriverManager.getDriver());
    }
}
