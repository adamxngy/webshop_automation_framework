package com.na.automation.core.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class ScreenshotUtils {
    public static Path takeScreenshot(WebDriver driver,  String testName) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        Path directory = Path.of("screenshots");
        Files.createDirectories(directory);
        Path destination = directory.resolve(testName + "_"+timestamp+ "_" + UUID.randomUUID()+ ".png");
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Files.write(destination, screenshot);
        return destination.toAbsolutePath();
    }
}
