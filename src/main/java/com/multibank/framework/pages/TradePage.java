/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.framework.pages;

import com.multibank.framework.base.BasePage;
import org.openqa.selenium.By;

/*
 * This class represents the trade page.
 * For some reason, the xpath and cssSelector in this class don't work,
 * I haven't been able to figure out why yet.
 */
public class TradePage extends BasePage {

    private By btcChart = By.cssSelector("canvas[data-name='pane-top-canvas']");
    private By buyButton = By.xpath("//button[.//span[text()='Buy']]");
    private By sellButton = By.xpath("//button[.//span[text()='Sell']]");
    private By limitTab = By.xpath("//button[.//span[text()='Limit']]");
    private By marketTab = By.xpath("//button[.//span[translate(normalize-space(.), 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz')='market'] or .//span[text()='Market']]");
    private By bitcoin = By.xpath("//span[text()='Bitcoin']");

    public TradePage() {
        super();
    }

    public boolean isBtcChartVisible() {
        return isVisible(btcChart);
    }

    public void selectBitcoin() {
        click(bitcoin);
    }

    public void selectLimitOrder() {
        click(limitTab);
    }

    public void selectMarketOrder() {
        click(marketTab);
    }

    public void clickBuy() {
        click(buyButton);
    }

    public void clickSell() {
        click(sellButton);
    }
}
