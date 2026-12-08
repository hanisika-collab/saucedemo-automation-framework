
package com.hanisika.tests;

import org.openqa.selenium.WebDriver;
import com.hanisika.factory.BrowserStackDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.hanisika.pages.LoginPage;
import com.hanisika.pages.ProductsPage;

public class ProductsTest {

   public  WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod(alwaysRun = true)
    public void setup() {

    	driver = BrowserStackDriver.createDriver();
        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        // Login
        loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // Wait for successful login
        WebDriverWait wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );

        wait.until(
            ExpectedConditions.urlContains("inventory.html")
        );

        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Initialize Products Page
        productsPage = new ProductsPage(driver);
    }

    @Test(groups = {"products", "smoke"})
    public void verifyProductsPage() {

        String actualTitle = productsPage.getProductsTitle();

        Assert.assertEquals(
            actualTitle,
            "Products",
            "Products page was not displayed!"
        );
    }

    @Test(groups = {"cart", "smoke"})
    public void verifyAddToCart() {

        productsPage.addBackpackToCart();

        String actualBadge = productsPage.getCartBadge();

        Assert.assertEquals(
            actualBadge,
            "1",
            "Product was not added to cart!"
        );
    }
    




    @Test(groups = {"login", "smoke"})
public void verifyLogout() {

    productsPage.openMenu();

    productsPage.clickLogout();

    productsPage.waitForLoginPage();

    Assert.assertTrue(
        driver.getCurrentUrl().equals("https://www.saucedemo.com/"),
        "User was not redirected to the login page!"
    );

    Assert.assertTrue(
        driver.findElement(
            org.openqa.selenium.By.id("login-button")
        ).isDisplayed(),
        "Login button is not visible after logout!"
    );
}


    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
    
  
}
