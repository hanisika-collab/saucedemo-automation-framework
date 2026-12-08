
package com.hanisika.tests;

import org.openqa.selenium.WebDriver;
import com.hanisika.factory.BrowserStackDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.hanisika.pages.LoginPage;

public class LoginTest {

    public WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    public void setup() {

    	driver = BrowserStackDriver.createDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
    }

    @Test(
    	    dataProvider = "loginData",
    	    dataProviderClass = LoginDataProvider.class,
    	    groups = {"login", "smoke"}
    	)
    public void verifyLogin(
            String username,
            String password,
            boolean expectedSuccess) {

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        if (expectedSuccess) {

            Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Login should have succeeded!"
            );

        } else {

            Assert.assertTrue(
                loginPage.getErrorMessage().length() > 0,
                "Login error message was not displayed!"
            );
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
