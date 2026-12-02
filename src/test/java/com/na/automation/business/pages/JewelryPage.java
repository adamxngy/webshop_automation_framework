package com.na.automation.business.pages;

import com.na.automation.core.page.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class JewelryPage extends AbstractPage {
    public JewelryPage(WebDriver driver) {
        super(driver);
    }

    public ProductPage openProduct(String productName) {
        logger.info("Opening jewelry product: {}", productName);
        By productLocator = By.linkText(productName);
        wait.until(ExpectedConditions.elementToBeClickable(productLocator)).click();

        return new ProductPage(driver);
    }
}
