/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.framework.pages;

import com.multibank.framework.base.BasePage;
import org.openqa.selenium.By;

/*
 * This class represents the dashboard page.
 */
public class DashboardPage extends BasePage {

    private By topNav = By.cssSelector("nav");
    private By tradeMenu = By.xpath("//div[contains(@class,'style_menu-item') and contains(., 'Trade')]");
    private By logo = By.cssSelector("img.style_logo__Z8paE");

    public DashboardPage() {
        super();
    }

    public boolean isLoaded() {
        return isVisible(topNav) && isVisible(logo);
    }

    public TradePage openTradePage() {
        click(tradeMenu);
        return new TradePage();
    }
}
