
package com.hanisika.listeners;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.hanisika.tests.LoginTest;
import com.hanisika.tests.ProductsTest;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
    	updateBrowserStackStatus(result);
        System.out.println("TEST FAILED: " + result.getName());

        Object testClass = result.getInstance();
        WebDriver driver = null;

        if (testClass instanceof LoginTest) {
            driver = ((LoginTest) testClass).driver;
        } else if (testClass instanceof ProductsTest) {
            driver = ((ProductsTest) testClass).driver;
        }

        if (driver != null) {
            takeScreenshot(driver, result.getName());
        } else {
            System.out.println("Screenshot not captured: WebDriver is null.");
        }
    }
    


    @Override
    public void onTestSuccess(ITestResult result) {
    	updateBrowserStackStatus(result);
        System.out.println("TEST PASSED: " + result.getName());
    }

    private void takeScreenshot(WebDriver driver, String testName) {

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss")
                .format(new Date());

        File source = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        File destination = new File(
                "screenshots/" + testName + "_" + timestamp + ".png"
        );

        try {
            Files.createDirectories(destination.toPath().getParent());

            Files.copy(
                    source.toPath(),
                    destination.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Screenshot saved: "
                    + destination.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Could not save screenshot: " + e.getMessage());
        }
        
        
    }
    private void updateBrowserStackStatus(ITestResult result) {

        WebDriver driver = null;

        Object testClass = result.getInstance();

        if (testClass instanceof LoginTest) {
            driver = ((LoginTest) testClass).driver;
        } else if (testClass instanceof ProductsTest) {
            driver = ((ProductsTest) testClass).driver;
        }

        if (driver != null) {

            String status = result.isSuccess() ? "passed" : "failed";

            String reason = result.isSuccess()
                    ? "Test passed successfully"
                    : "Test failed: " + result.getName();

            reason = reason.replace("\\", "\\\\")
                           .replace("\"", "\\\"");

            String script = "browserstack_executor: {\"action\": \"setSessionStatus\","
                    + "\"arguments\": {\"status\":\"" + status
                    + "\", \"reason\":\"" + reason + "\"}}";

            ((JavascriptExecutor) driver).executeScript(script);
        }
    }
}
