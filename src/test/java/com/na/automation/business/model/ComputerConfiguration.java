package com.na.automation.business.model;

public class ComputerConfiguration {
    private final String productName;
    private final String processor;
    private final String ram;
    private final boolean hdd400;
    private final boolean windows10;
    private final boolean allSoftware;

    public ComputerConfiguration(String productName, String processor, String ram, boolean hdd400, boolean windows10, boolean allSoftware) {
        this.productName = productName;
        this.processor = processor;
        this.ram = ram;
        this.hdd400 = hdd400;
        this.windows10 = windows10;
        this.allSoftware = allSoftware;
    }

    public String getProductName() {
        return productName;
    }

    public String getProcessor() {
        return processor;
    }

    public String getRam() {
        return ram;
    }

    public boolean isHdd400() {
        return hdd400;
    }

    public boolean isWindows10() {
        return windows10;
    }

    public boolean isAllSoftware() {
        return allSoftware;
    }
}
