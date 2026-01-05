package com.swaglab.pages;


import com.swaglab.utils.CustomSoftAssertion;
import com.swaglab.utils.ElementActions;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage {
    //code
    //locators
    private final By finishButton = By.id("finish");
    private final By confirmationMessage = By.cssSelector(".complete-header");
    //variables
    private WebDriver driver;

    //constructor
    public OverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    //actions
    @Step("Click finish button")
    public OverviewPage clickFinishButton() {
        //code
        ElementActions.clickElement(driver , finishButton);
        return this;
    }

    @Step("Get Confirmation Message")
    public String getConfirmationMessage() {
        //code
        return ElementActions.getText(driver , confirmationMessage);
    }

    //Assertions can be added here as needed
    @Step("Assert overview page is displayed")
    public OverviewPage assertConfirmationMessage ( String expectedMessage) {
        CustomSoftAssertion.softAssertion.assertEquals( getConfirmationMessage(), expectedMessage , "Confirmation message does not match!");
        return this;
    }

}