package com.na.automation.business.pages;

import com.na.automation.core.page.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SearchResultsPage extends AbstractPage {
    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductDisplayed(String productName) {
        logger.debug("Checking search result: {}", productName);
        By productLocator = By.linkText(productName);

        return wait.until(ExpectedConditions.visibilityOfElementLocated(productLocator)).isDisplayed();
    }

    public ProductPage openProduct(String productName) {
        logger.info("Opening product: {}", productName);
        By productLocator = By.linkText(productName);

        wait.until(ExpectedConditions.elementToBeClickable(productLocator)).click();

        return new ProductPage(driver);
    }
}
