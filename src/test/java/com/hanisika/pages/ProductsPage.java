
package com.hanisika.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class ProductsPage {

    WebDriver driver;
    WebDriverWait wait;

    // Locators
    private By productsTitle = By.className("title");

    private By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private By shoppingCartBadge =
            By.className("shopping_cart_badge");

    // Constructor
    public ProductsPage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
            driver,
            Duration.ofSeconds(10)
        );
    }

    // Get page title
    public String getProductsTitle() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(productsTitle)
        ).getText();
    }

    // Add backpack to cart
    public void addBackpackToCart() {

        wait.until(
            ExpectedConditions.elementToBeClickable(addBackpackButton)
        ).click();
    }

    // Get cart quantity
    public String getCartBadge() {

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(shoppingCartBadge)
        ).getText();
    }
}
