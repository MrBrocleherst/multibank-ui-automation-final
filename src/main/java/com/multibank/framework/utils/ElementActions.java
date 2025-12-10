/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.framework.utils;

import com.multibank.framework.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ElementActions {

    public static void safeClick(By locator) {
        var driver = DriverFactory.getDriver();
        var el = WaitUtils.waitForElementClickable(locator);
        try {
            el.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    public static void safeType(By locator, String text) {
        var el = WaitUtils.waitForElementVisible(locator);
        try {
            el.clear();
            el.sendKeys(text);
        } catch (Exception e) {
            ((JavascriptExecutor) DriverFactory.getDriver()).executeScript("arguments[0].value = arguments[1];", el, text);
        }
    }
}
