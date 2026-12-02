package com.na.automation.business.pages;

import com.na.automation.core.page.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WishlistPage extends AbstractPage {
    public WishlistPage(WebDriver driver) {
        super(driver);
    }

    public boolean containsProduct(String productName) {
        logger.debug("Checking wishlist for: {}", productName);
        By productLocator = By.linkText(productName);

        return wait.until(ExpectedConditions.visibilityOfElementLocated(productLocator)).isDisplayed();
    }

    private WebElement getProductRow(String productName) {
        By productRowLocator = By.xpath("//tr[.//a[normalize-space(.)='" + productName + "']]");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productRowLocator));
    }

    public String getProductPrice(String productName) {
        logger.debug("Reading wishlist price of: {}", productName);
        WebElement productRow = getProductRow(productName);
        WebElement priceElement = productRow.findElement(By.cssSelector("td.unit-price span.product-unit-price"));
        return priceElement.getText().trim();
    }

    public int getProductQuantity(String productName) {
        logger.debug("Reading wishlist quantity of: {}", productName);
        WebElement productRow = getProductRow(productName);
        WebElement quantityInput = productRow.findElement(By.cssSelector("input.qty-input"));
        return Integer.parseInt(quantityInput.getDomProperty("value"));
    }

    @FindBy(css = "input[name='updatecart']")
    private WebElement updateWishlistButton;

    public WishlistPage removeProduct(String productName) {
        logger.info("Removing product from wishlist: {}", productName);
        WebElement productRow = getProductRow(productName);
        WebElement removeCheckBox = productRow.findElement(By.cssSelector("input[name='removefromcart']"));

        if (!removeCheckBox.isSelected()) {
            removeCheckBox.click();
        }
        wait.until(ExpectedConditions.elementToBeClickable(updateWishlistButton)).click();
        return this;
    }

    public boolean isProductAbsent(String productName) {
        logger.debug("Checking whether product is absent: {}", productName);
        By productLocator = By.xpath("//tr[.//a[normalize-space(.)='" + productName + "']]");
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(productLocator));
    }
}
