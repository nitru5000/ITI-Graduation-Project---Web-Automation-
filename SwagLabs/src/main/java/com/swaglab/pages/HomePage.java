package com.swaglab.pages;
import com.swaglab.utils.*;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class HomePage {

    //variables
    private WebDriver driver;
    //locators
    private final By cartIcon = By.cssSelector("[data-test='shopping-cart-link']");
    //constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }
    //actions
    @Step("Navigate to home page")
    public HomePage navigateToHomePage() {
        //code
        BrowserActions.navigateToURL(driver, PropertiesUtils.getPropertyValue("homeURL"));
        return this;
    }

    @Step("Add specific product to cart: {0}")
    public HomePage addSpecificProductToCart(String productName) {
        //code
        LogsUtil.info("Adding " + productName + " to cart");
        By addToCartButton = RelativeLocator.with(By.tagName("button")).below(By.xpath("//div[.='" + productName + "']"));
        ElementActions.clickElement(driver, addToCartButton);
        return this;
    }

    @Step("Click on cart icon")
    public CartPage clickCartIcon(){
        //code
        ElementActions.clickElement(driver, cartIcon);
        return new CartPage(driver);
    }

    //validations
    @Step("Assert product added to cart: {0}")
    public HomePage assertProductAddedToCart(String productName) {
        //code
        By addToCartButton = RelativeLocator.with(By.tagName("button")).below(By.xpath("//div[.='" + productName + "']"));
        String actualValue = ElementActions.getText(driver, addToCartButton);
        Validation.validateEquals(actualValue, "Remove", "Product not added to cart");
        return this;
    }
}
