package com.na.automation.business.service;

import com.na.automation.business.model.ComputerConfiguration;
import com.na.automation.core.config.ConfigurationReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ComputerDataService {
    private static final Logger logger = LogManager.getLogger(ComputerDataService.class);
    public static ComputerConfiguration getComputerConfiguration() {
        logger.debug("Preparing computer configuration test data");
        return new ComputerConfiguration(
                ConfigurationReader.getProperty("computer.name"),
                ConfigurationReader.getProperty("computer.processor"),
                ConfigurationReader.getProperty("computer.ram"),
                Boolean.parseBoolean(ConfigurationReader.getProperty("computer.hdd400")),
                Boolean.parseBoolean(ConfigurationReader.getProperty("computer.windows10")),
                Boolean.parseBoolean(ConfigurationReader.getProperty("computer.all.software"))
        );
    }
}
