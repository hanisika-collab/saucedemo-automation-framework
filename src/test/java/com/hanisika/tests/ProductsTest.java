
package com.hanisika.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.hanisika.pages.LoginPage;
import com.hanisika.pages.ProductsPage;

public class ProductsTest {

    WebDriver driver;

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://www.saucedemo.com/");

        // Login
        loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");

        loginPage.enterPassword("secret_sauce");

        loginPage.clickLogin();

        // Initialize Products Page
        productsPage = new ProductsPage(driver);
    }

    @Test
    public void verifyProductsPage() {

        String actualTitle = productsPage.getProductsTitle();

        Assert.assertEquals(
            actualTitle,
            "Products",
            "Products page was not displayed!"
        );
    }

    @Test
    public void verifyAddToCart() {

        productsPage.addBackpackToCart();

        String actualBadge = productsPage.getCartBadge();

        Assert.assertEquals(
            actualBadge,
            "1",
            "Product was not added to cart!"
        );
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }
}
 