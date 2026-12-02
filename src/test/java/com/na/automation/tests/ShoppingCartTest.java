package com.na.automation.tests;

import com.na.automation.business.model.ComputerConfiguration;
import com.na.automation.business.pages.*;
import com.na.automation.business.service.ComputerDataService;
import com.na.automation.business.service.ComputerService;
import com.na.automation.core.config.ConfigurationReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.na.automation.core.annotations.TestCaseId;

import java.math.BigDecimal;

public class ShoppingCartTest  extends BaseTest {
    @TestCaseId("TC-03")
    @Test
    public void configureAndManageComputer() {
        // select computer to configure
        ComputerConfiguration configuration = ComputerDataService.getComputerConfiguration();
        String productName = configuration.getProductName();

        HomePage homePage = new HomePage(driver).open();

        Assert.assertTrue(homePage.isOpened(), "home page should be open");

        ComputersPage computersPage = homePage.openComputersCategory();
        DesktopsPage desktopsPage = computersPage.openDesktops();
        ConfigureComputerPage computerPage = desktopsPage.openComputer(productName);

        Assert.assertEquals(computerPage.getProductName(), productName, "correct computer page should be displayed");

        // configure computer
        ComputerService.configureComputer(computerPage, configuration);

        Assert.assertEquals(computerPage.getSelectedProcessor(), configuration.getProcessor(), "incorrect processor selected");
        Assert.assertEquals(computerPage.getSelectedRam(), configuration.getRam(), "incorrect RAM selected");

        // selecting radio buttons
        Assert.assertTrue(computerPage.isHDD400GbSelected(), "400 GB HDD should be selected");
        Assert.assertTrue(computerPage.isWindows10Selected(), "windows 10 should be selected");

        // selecting checkboxes
        Assert.assertTrue(computerPage.areSOftwaresSelected(), "all software should be selected");

        // add to cart
        computerPage.addToCart();
        ShoppingCartPage shoppingCartPage = computerPage.openShoppingCart();

        Assert.assertEquals(shoppingCartPage.getProductName(productName), productName, "incorrect product in shopping cart");
        Assert.assertEquals(shoppingCartPage.getProductQuantity(productName), 1, "quantity should be 1");

        String attributes = shoppingCartPage.getProductAttributes(productName);

        Assert.assertTrue(attributes.contains(configuration.getProcessor()), "incorrect processor in cart");
        Assert.assertTrue(attributes.contains(configuration.getRam().split(" ")[0]), "incorrect RAM in cart");
        Assert.assertTrue(attributes.contains("400 GB"), "incorrect HDD in cart");
        Assert.assertTrue(attributes.contains("Windows 10"), "incorrect OS in cart");
        Assert.assertTrue(attributes.contains("Microsoft Office"), "Office missing from cart");
        Assert.assertTrue(attributes.contains("Acrobat Reader"), "Acrobart Reader missing from cart");
        Assert.assertTrue(attributes.contains("Total Commander"), "Total Commander missing from cart");

        // updating quantity
        int quantity = Integer.parseInt(ConfigurationReader.getProperty("cart.quantity"));
        shoppingCartPage.changeQuantity(productName, quantity);
        Assert.assertEquals(shoppingCartPage.getProductQuantity(productName), quantity, "incorrect cart quantity");

        BigDecimal unitPrice = parsePrice(shoppingCartPage.getProductUnitPrice(productName));
        BigDecimal expectedTotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
        BigDecimal actualTotal = parsePrice(shoppingCartPage.getProductSubtotal(productName));
        Assert.assertEquals(actualTotal.compareTo(expectedTotal), 0, "cart total should be equal tp unit price multiplied by quantity");

        // remove product
        shoppingCartPage.removeProduct(productName);
        Assert.assertTrue(shoppingCartPage.isProductAbsent(productName), "computer should be removed from the cart");
    }

    private BigDecimal parsePrice(String price) {
        String numericPrice = price.replaceAll("[^0-9.]", "");
        return new BigDecimal(numericPrice);
    }
}
