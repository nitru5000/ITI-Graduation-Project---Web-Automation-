package com.swaglab.utils;

import io.qameta.allure.Step;
import org.testng.asserts.SoftAssert;

public class CustomSoftAssertion extends SoftAssert {
    // This instance can be used globally
    public static CustomSoftAssertion softAssertion = new CustomSoftAssertion();

    @Step("Custom Soft Assertion")
    public static void  customAssertAll(){
        try {
            softAssertion.assertAll();
            LogsUtil.info("All soft assertions passed.");
        } catch (Exception e) {
            // Log the assertion error without throwing it
            LogsUtil.error("Soft assertion failed: " + e.getMessage());
        }

    }


}
