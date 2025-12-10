/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.framework.utils;

import com.multibank.framework.driver.DriverFactory;
import com.multibank.framework.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private static Duration getTimeout() {
        return Duration.ofSeconds(ConfigManager.getDefaultTimeout());
    }

    public static WebElement waitForElementVisible(By locator) {
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), getTimeout());
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementClickable(By locator) {
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), getTimeout());
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForTextPresent(By locator, String text) {
        WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), getTimeout());
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }
}
