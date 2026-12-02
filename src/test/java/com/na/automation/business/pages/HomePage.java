package com.na.automation.business.pages;

import com.na.automation.core.config.ConfigurationReader;
import com.na.automation.core.page.AbstractPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends AbstractPage {
    @FindBy(id = "nivo-slider")
    private WebElement nivoSlider;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        logger.info("Opening Demo Webshop");
        driver.get(ConfigurationReader.getProperty("base.url"));
        return this;
    }

    public boolean isOpened() {
        logger.info("Checking if homepage is open");
        return wait.until(ExpectedConditions.visibilityOf(nivoSlider)).isDisplayed();
    }

    @FindBy(id = "small-searchterms")
    private WebElement searchInput;

    @FindBy(css = "input.search-box-button")
    private WebElement searchButton;

    public SearchResultsPage searchFor(String productName) {
        logger.info("Searching for product: {}", productName);
        wait.until(ExpectedConditions.visibilityOf(searchInput)).sendKeys(productName);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        return new SearchResultsPage(driver);
    }

    @FindBy(css = "a.ico-login")
    private WebElement loginLink;

    public LoginPage openLoginPage() {
        logger.info("Opening login page");
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();

        return new LoginPage(driver);
    }

    @FindBy(css = "a.ico-logout")
    private WebElement logoutLink;

    public boolean isLoggedIn() {
        logger.info("Checking if user is logged in");
        return wait.until(ExpectedConditions.visibilityOf(logoutLink)).isDisplayed();
    }

    @FindBy(css = "ul.top-menu a[href='/jewelry']")
    private WebElement jewelryUrl;

    public JewelryPage openJewelryCategory() {
        logger.info("Opening Jewelry category");
        wait.until(ExpectedConditions.elementToBeClickable(jewelryUrl)).click();

        return new JewelryPage(driver);
    }

    public HomePage logout() {
        logger.info("Logging out");
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
        return new HomePage(driver);
    }

    public boolean isLoggedOut() {
        logger.info("Checking if user is logged out");
        return wait.until(ExpectedConditions.visibilityOf(loginLink)).isDisplayed();
    }

    @FindBy(css = "ul.top-menu a[href='/computers']")
    private WebElement computersUrl;

    public ComputersPage openComputersCategory() {
        logger.info("Opening Computers category");
        wait.until(ExpectedConditions.elementToBeClickable(computersUrl)).click();

        return new ComputersPage(driver);
    }
}
