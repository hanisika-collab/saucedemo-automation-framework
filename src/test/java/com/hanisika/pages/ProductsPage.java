
package com.hanisika.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {

    private By productsTitle = By.className("title");
    private By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");
    private By shoppingCartBadge =
            By.className("shopping_cart_badge");
    private By menuButton = By.id("react-burger-menu-btn");
    private By logoutButton = By.id("logout_sidebar_link");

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
    
    public void openMenu() {
        waitForClickability(menuButton).click();
    }

    public void clickLogout() {
        waitForClickability(logoutButton).click();
    }

    public void waitForLoginPage() {
    waitForVisibility(By.id("login-button"));
}

}
