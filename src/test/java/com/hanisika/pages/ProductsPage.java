
package com.hanisika.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private By productsTitle = By.className("title");
    private By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");
    private By shoppingCartBadge =
            By.className("shopping_cart_badge");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getProductsTitle() {
        return waitForVisibility(productsTitle).getText();
    }

    public void addBackpackToCart() {
        waitForClickability(addBackpackButton).click();
    }

    public String getCartBadge() {
        return waitForVisibility(shoppingCartBadge).getText();
    }
}
