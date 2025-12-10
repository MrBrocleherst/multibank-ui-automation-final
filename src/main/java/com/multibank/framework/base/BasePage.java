/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.framework.base;

import com.multibank.framework.driver.DriverFactory;
import com.multibank.framework.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class BasePage {
    protected WebDriver driver;

    public BasePage() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    protected WebElement find(By locator) {
        return WaitUtils.waitForElementVisible(locator);
    }

    protected void click(By locator) {
        WaitUtils.waitForElementClickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement el = WaitUtils.waitForElementVisible(locator);
        el.clear();
        el.sendKeys(text);
    }

    protected String getText(By locator) {
        return WaitUtils.waitForElementVisible(locator).getText();
    }

    protected boolean isVisible(By locator) {
        try {
            return !driver.findElements(locator).isEmpty() && WaitUtils.waitForElementVisible(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
