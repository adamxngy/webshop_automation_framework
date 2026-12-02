package com.na.automation.business.pages;

import com.na.automation.core.page.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage extends AbstractPage {
    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductDisplayed(String productName) {
        logger.debug("Checking displayed product: {}", productName);
        By productTitle = By.xpath("//div[contains(@class,'product-name')]/h1");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).getText().equals(productName);
    }

    @FindBy(css = "div.product-name h1")
    private WebElement productName;

    @FindBy(css = "div.product-price span")
    private WebElement productPrice;

    public String getProductName() {
        logger.debug("Reading product name");
        return wait.until(ExpectedConditions.visibilityOf(productName)).getText();
    }

    public String getProductPrice() {
        logger.debug("Reading product price");
        return wait.until(ExpectedConditions.visibilityOf(productPrice)).getText();
    }

    @FindBy(css = "input[value='Add to compare list']")
    private WebElement addToCompareListButton;

    public ComparisonPage addToCompareList() {
        logger.info("Adding product to comparison list");
        wait.until(ExpectedConditions.elementToBeClickable(addToCompareListButton)).click();
        return new ComparisonPage((driver));
    }

    @FindBy(id = "add-to-wishlist-button-14")
    private WebElement addToWishlistButton;

    @FindBy(css = "div.bar-notification")
    private WebElement notification;

    public ProductPage addToWishList() {
        logger.info("Adding product to wishlist");
        wait.until(ExpectedConditions.elementToBeClickable(addToWishlistButton)).click();
        wait.until(ExpectedConditions.visibilityOf(notification));
        return this;
    }

    @FindBy(css = "a.ico-wishlist")
    private WebElement wishlistUrl;

    public WishlistPage openWishlist() {
        logger.info("Opening wishlist");
        wait.until(ExpectedConditions.elementToBeClickable(wishlistUrl)).click();
        return new WishlistPage(driver);
    }
}
