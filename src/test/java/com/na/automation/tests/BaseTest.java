package com.na.automation.tests;

import com.na.automation.core.driver.DriverFactory;
import com.na.automation.core.utils.ScreenshotUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.nio.file.Path;

import org.openqa.selenium.Dimension;

public abstract class BaseTest {
    private static final Logger logger = LogManager.getLogger(BaseTest.class);

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        String browser = System.getProperty("browser", "firefox");
        boolean headless = Boolean.parseBoolean(System.getProperty("headless","false"));
        logger.info("Starting browser: {}", browser);
        logger.info("Headless mode: {}", headless);
        driver = DriverFactory.createDriver(browser);
        if ( headless) {
            driver.manage().window().setSize(new Dimension(1920,1080));
            logger.debug("Browser windows size set to 1920x1080");
        } else {
            driver.manage().window().maximize();
            logger.debug("Broswer windows maximized");
        }
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        String testName = result.getMethod().getMethodName();

        try {
            if (result.getStatus() == ITestResult.FAILURE) {
                logger.error("Test failed: " + testName, result.getThrowable());
                if (driver != null) {
                    try {
                        Path screenshotPath = ScreenshotUtils.takeScreenshot(driver, testName);
                        logger.info("Screenshot saved: {}", screenshotPath);
                    } catch (Exception e) {
                        logger.error("Failed to capture screenshot", e);
                    }
                }
            } else if (result.getStatus() == ITestResult.SUCCESS) {
                logger.info("Test passed: {}", testName);
            } else if (result.getStatus() == ITestResult.SKIP) {
                logger.warn("Test skipped: {}", testName);
            }
        } finally {
            if (driver != null) {
                logger.info("Closing browser");
                driver.quit();
                driver = null;
            }
        }

    }
}
