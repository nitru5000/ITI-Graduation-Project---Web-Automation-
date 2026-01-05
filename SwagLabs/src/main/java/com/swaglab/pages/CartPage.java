package com.swaglab.pages;

import com.swaglab.utils.CustomSoftAssertion;
import com.swaglab.utils.ElementActions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;

public class CartPage {
    //locators
    private final By productName = By.cssSelector(".inventory_item_name");
    private final By productPrice = By.cssSelector(".inventory_item_price");
    private final By checkoutButton = By.cssSelector(".checkout_button");
    //variables
    private WebDriver driver;

    //constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    //actions
    @Step("Get product name from cart page")
    public String getProductName(){
        //code
        return ElementActions.getText(driver, productName);
    }

    @Step("Get product price from cart page")
    public String getProductPrice(){
        //code
        return ElementActions.getText(driver, productPrice);
    }

    @Step("Click on checkout button")
    public InformationPage clickCheckoutButton(){
        //code
        ElementActions.clickElement(driver, checkoutButton);
        return new InformationPage(driver);
    }

    //validations
    @Step("Assert product details in cart page")
    public CartPage assertProductDetails(String productName, String productPrice) {
        //code
        String actualProductName = getProductName();
        String actualProductPrice = getProductPrice();
        CustomSoftAssertion.softAssertion.assertEquals(actualProductName, productName, "Product name mismatch");
        CustomSoftAssertion.softAssertion.assertEquals(actualProductPrice, productPrice, "Product price mismatch");
        return this;
    }
}
