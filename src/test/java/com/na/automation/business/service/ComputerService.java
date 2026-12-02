package com.na.automation.business.service;

import com.na.automation.business.model.ComputerConfiguration;
import com.na.automation.business.pages.ConfigureComputerPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ComputerService {
    private static final Logger logger = LogManager.getLogger(ComputerService.class);
    public static void configureComputer(ConfigureComputerPage computerPage, ComputerConfiguration configuration) {
        logger.info("Configuring computer: {}", configuration.getProductName());
        computerPage.selectProcessor(configuration.getProcessor());
        computerPage.selectRam(configuration.getRam());

        if(configuration.isHdd400()) {
            computerPage.selectHdd400();
        }

        if (configuration.isWindows10()) {
            computerPage.selectWindows10();
        }

        if(configuration.isAllSoftware()) {
            computerPage.selectSoftware();
        }
        logger.info("Computer configuration completed");
    }
}
