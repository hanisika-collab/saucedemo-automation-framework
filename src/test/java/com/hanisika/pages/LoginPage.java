
package com.hanisika.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        waitForVisibility(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        waitForVisibility(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        waitForClickability(loginButton).click();
    }

    public String getErrorMessage() {
        return waitForVisibility(errorMessage).getText();
    }
}
