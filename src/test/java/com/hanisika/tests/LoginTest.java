
package com.hanisika.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.hanisika.pages.LoginPage;

public class LoginTest {

    WebDriver driver;
    LoginPage loginPage;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLogin() {

        loginPage.enterUsername("standard_user");

        loginPage.enterPassword("secret_sauce");

        loginPage.clickLogin();

        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(
            actualUrl.contains("inventory.html"),
            "Login failed!"
        );
    }

    @Test
    public void invalidLogin() {

        loginPage.enterUsername("wrong_user");

        loginPage.enterPassword("wrong_password");

        loginPage.clickLogin();

        String errorMessage = driver.findElement(
            By.cssSelector("[data-test='error']")
        ).getText();

        Assert.assertTrue(
            errorMessage.contains(
                "Username and password do not match"
            ),
            "Expected error message was not displayed!"
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
