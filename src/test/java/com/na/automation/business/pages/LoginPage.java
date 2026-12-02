package com.na.automation.business.pages;

import com.na.automation.business.model.User;
import com.na.automation.core.page.AbstractPage;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends AbstractPage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "Email")
    private WebElement emailInput;

    @FindBy(id = "Password")
    private WebElement passwordInput;

    @FindBy(css = "input.login-button")
    private WebElement loginButton;

    public HomePage login(User user) {
        logger.info("Logging in as a registeres user");
        wait.until(ExpectedConditions.visibilityOf(emailInput));

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input', {bubbles: true}));" +
                        "arguments[0].dispatchEvent(new Event('change', {bubbles: true}));",
                emailInput, user.getEmail());

        wait.until(ExpectedConditions.visibilityOf(passwordInput)).sendKeys(user.getPassword());

        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

        return new HomePage(driver);
    }
}
