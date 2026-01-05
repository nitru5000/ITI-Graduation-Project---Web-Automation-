package com.swaglab.pages;


import com.swaglab.driver.DriverManager;
import com.swaglab.utils.*;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.swaglab.utils.PropertiesUtils.getPropertyValue;

public class InformationPage {
    //locators
    private final By firstName = By.id("first-name");
    private final By lastName = By.id("last-name");
    private final By postalCode = By.id("postal-code");
    private final By continueButton = By.id("continue");




    //code
    //variables
    private WebDriver driver;

    //constructor
    public InformationPage(WebDriver driver) {
        this.driver = driver;
    }

    private final By errorMessage = By.cssSelector("[data-test='error']");

    //actions
    @Step("Fill information form: First Name: {0}, Last Name: {1}, Postal Code: {2}")
    public InformationPage fillInformationForm(String firstName, String lastName, String postalCode) {
        //code
        ElementActions.sendData(driver , this.firstName, firstName);
        ElementActions.sendData(driver , this.lastName, lastName);
        ElementActions.sendData(driver , this.postalCode, postalCode);
        LogsUtil.info("Filled information form with First Name:", firstName,
                ", Last Name:", lastName,
                ", Postal Code:", postalCode);
        return this;
    }

    @Step("Click continue button")
    public InformationPage clickContinueButton() {
        //code
        ElementActions.clickElement(driver, continueButton);
        LogsUtil.info("Clicked continue button on information page");
        return this ;
    }

    @Step("Get Error message")
    public String getErrorMessage() {
        return ElementActions.getText(driver, errorMessage);
    }


    //validations
    @Step("Assert information page")
    public InformationPage assertInformationPage(String firstName, String lastName, String postalCode) {
        //code
        CustomSoftAssertion.softAssertion.assertEquals(ElementActions.getInputText(driver ,this.firstName), firstName);
        CustomSoftAssertion.softAssertion.assertEquals(ElementActions.getInputText(driver, this.lastName), lastName);
        CustomSoftAssertion.softAssertion.assertEquals(ElementActions.getInputText(driver, this.postalCode), postalCode);
        LogsUtil.info("Asserted information page with First Name:", firstName,
                ", Last Name:", lastName,
                ", Postal Code:", postalCode);
        return this;
    }

    @Step (" Assert empty fields error message")
    public InformationPage assertEmptyFieldsErrorMsg() {
        Validation.validateEquals(getErrorMessage(), getPropertyValue("infoPageErrorMsg"), "Empty fields error message mismatch");
        LogsUtil.info("Asserted empty fields error message on information page");
        return this;
    }

    @Step (" Asserted empty Zip Code field error message")

    public InformationPage assertEmptyZipCodeErrorMsg() {
        Validation.validateEquals(getErrorMessage(), getPropertyValue("ZipCodeErrorMsg"), "Zip Code Field error message mismatch");
        LogsUtil.info("Asserted empty Zip Code field error message on information page");
        return this;
    }

    @Step(" assert continue button is clicked")
    public InformationPage assertContinueButtonClicked() {
        Validation.validateEquals(getPropertyValue("infoPageUrl") , DriverManager.getCurrentUrl() , "Continue button click failed, URL mismatch");
        LogsUtil.info("Asserted continue button click on information page");
        return this;
    }

}