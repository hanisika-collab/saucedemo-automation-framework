
package com.hanisika.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    // Locators
    private By productsTitle = By.className("title");

    private By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private By shoppingCartBadge =
            By.className("shopping_cart_badge");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get page title
    public String getProductsTitle() {
        return driver.findElement(productsTitle).getText();
    }

    // Add backpack to cart
    public void addBackpackToCart() {
        driver.findElement(addBackpackButton).click();
    }

    // Get cart quantity
    public String getCartBadge() {
        return driver.findElement(shoppingCartBadge).getText();
    }
}
