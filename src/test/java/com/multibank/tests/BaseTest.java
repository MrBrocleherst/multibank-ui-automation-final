/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.tests;

import com.multibank.framework.config.ConfigManager;
import com.multibank.framework.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    @Parameters({ "browser", "headless" })
    public void setUp(@Optional String browser, @Optional String headless) {
        String br = browser == null ? ConfigManager.getBrowser() : browser;
        boolean hd = headless == null ? ConfigManager.isHeadless() : Boolean.parseBoolean(headless);
        DriverFactory.initDriver(br, hd);
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigManager.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
