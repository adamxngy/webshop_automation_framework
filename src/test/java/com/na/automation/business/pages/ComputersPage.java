package com.na.automation.business.pages;

import com.na.automation.core.page.AbstractPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ComputersPage extends AbstractPage {
    public ComputersPage(WebDriver driver) {
        super(driver);
    }

    public DesktopsPage openDesktops() {
        logger.info("Opening Desktops category");
        By desktopsUrl = By.cssSelector(".sub-category-item a[href='/desktops']");
        wait.until(ExpectedConditions.elementToBeClickable(desktopsUrl)).click();
        return new DesktopsPage(driver);
    }
}
