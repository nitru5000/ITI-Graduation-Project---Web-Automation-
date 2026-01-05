package com.swaglab.listeners;

import com.swaglab.utils.*;
import org.testng.*;

import java.io.File;

import static com.swaglab.utils.PropertiesUtils.loadProperties;

/**
 * Custom TestNG listener for handling:
 * - Test execution lifecycle events (start and finish)
 * - Test method invocation events
 * - Test result logging, screenshots, and attaching logs to reports
 *
 * Implements the following TestNG interfaces:
 * 1. IExecutionListener       -> For global test suite start/finish events
 * 2. ITestListener            -> For individual test case events (success, failure, skip)
 * 3. IInvokedMethodListener   -> For before/after method invocation actions
 */
public class TestNGListener implements IExecutionListener, ITestListener, IInvokedMethodListener {

    // Folders for test artifacts
    File allure_results = new File("test-outputs/allure-results"); // Allure report results folder
    File logs = new File("test-outputs/Logs");                     // Logs folder
    File screenshots = new File("test-outputs/screenshots");       // Screenshots folder

    /**
     * Triggered once before any test execution starts.
     * Initializes environment by loading properties and cleaning/creating necessary directories.
     */
    @Override
    public void onExecutionStart() {
        LogsUtil.info("Test Execution started");

        // Load configuration properties
        loadProperties();

        // Delete previous Allure results
        FilesUtil.deleteFiles(allure_results);

        // Clean logs and screenshots directories
        FilesUtil.cleanDirectory(logs);
        FilesUtil.cleanDirectory(screenshots);

        // Ensure folders exist for new test run
        FilesUtil.createDirectory(allure_results);
        FilesUtil.createDirectory(logs);
        FilesUtil.createDirectory(screenshots);
    }

    /**
     * Triggered once after all tests have finished execution.
     */
    @Override
    public void onExecutionFinish() {
        LogsUtil.info("Test Execution finished");
    }

    /**
     * Called after each test method invocation.
     * Handles custom assertions, screenshots, and attaching logs to Allure.
     *
     * @param method      The invoked test method information.
     * @param testResult  The result of the test execution.
     */
    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            // Check all custom soft assertions
            CustomSoftAssertion.customAssertAll();

            // Take screenshot based on test status
            switch (testResult.getStatus()) {
                case ITestResult.SUCCESS ->
                        ScreenshotsUtil.takeScreenshot("passed-" + testResult.getName());
                case ITestResult.FAILURE ->
                        ScreenshotsUtil.takeScreenshot("failed-" + testResult.getName());
                case ITestResult.SKIP ->
                        ScreenshotsUtil.takeScreenshot("skipped-" + testResult.getName());
            }

            // Attach logs to Allure report
            AllureUtil.attacheLogsToAllureReport();
        }
    }

    /**
     * Triggered when a test case passes.
     *
     * @param result Test result information.
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        LogsUtil.info("Test case", result.getName(), "Passed");
    }

    /**
     * Triggered when a test case fails.
     *
     * @param result Test result information.
     */
    @Override
    public void onTestFailure(ITestResult result) {
        LogsUtil.info("Test case", result.getName(), "Failed");
        // Take a screenshot for failed test
        ScreenshotsUtil.takeScreenshot("Failed-" + result.getName());
    }

    /**
     * Triggered when a test case is skipped.
     *
     * @param result Test result information.
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        LogsUtil.info("Test case", result.getName(), "Skipped");
        // Take a screenshot for skipped test
        ScreenshotsUtil.takeScreenshot("Skipped-" + result.getName());
    }
}
