package com.na.automation.business.pages;

import com.na.automation.core.page.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class ComparisonPage extends AbstractPage {
    public ComparisonPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        logger.debug("Checking whether comparison page is displayed");
        return wait.until(ExpectedConditions.urlContains("/compareproducts"));
    }

    public boolean containsProduct(String productName) {
        logger.debug("Checking comparison list for: {}", productName);
        By productLocator = By.xpath("//tr[contains(@class,'product-name')]//a[normalize-space(.)='"+ productName + "']");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productLocator)).isDisplayed();

     //   "%s".formatted(productName)
    }

    public String getProductPrice(String productName) {
        logger.debug("Reading comparison price of: {}", productName);
        By productNameLocator = By.xpath("//tr[contains(@class,'product-name')]//a[normalize-space(.)='" + productName + "']");
        WebElement productLink = wait.until(ExpectedConditions.visibilityOfElementLocated(productNameLocator));

        WebElement productCell = productLink.findElement(By.xpath("./.."));
        List<WebElement> nameCells = driver.findElements(By.cssSelector("tr.product-name td"));

        int productColumnIndex = nameCells.indexOf(productCell);
        List<WebElement> priceCells = driver.findElements(By.cssSelector("tr.product-price td"));

        return priceCells.get(productColumnIndex).getText().trim();
    }

    @FindBy(css = "a.clear-list")
    private WebElement clearListButton;

    public ComparisonPage clearList() {
        logger.info("Clearing comparison list");
        wait.until(ExpectedConditions.elementToBeClickable(clearListButton)).click();
        return this;
    }
    public boolean isProductAbsent(String productName) {
        logger.debug("Checking whether product is absent: {}", productName);
        By productLocator = By.xpath("//tr[contains(@class,'product-name')]//a[normalize-space(.)='" + productName + "']");
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(productLocator));
    }
}
