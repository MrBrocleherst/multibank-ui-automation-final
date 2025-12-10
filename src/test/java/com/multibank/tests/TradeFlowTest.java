/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.tests;

import com.multibank.framework.listeners.RetryAnalyzer;
import com.multibank.framework.pages.DashboardPage;
import com.multibank.framework.pages.LoginPage;
import com.multibank.framework.pages.TradePage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

/*
 * This test checks if the trade page is loaded and if the BTC chart is visible.
 */
@Listeners({ com.multibank.framework.listeners.TestListener.class })
public class TradeFlowTest extends BaseTest {

    @Test(description = "Smoke: navigate to trade, check chart and buy button", retryAnalyzer = RetryAnalyzer.class)
    public void testTradePagePublicElements() {
        LoginPage login = new LoginPage();
        try {
            if (login.isLoginTitleVisible()) {
                // just acknowledgement
            }
        } catch (Exception ignored) { }

        DashboardPage dash = new DashboardPage();
        Assert.assertTrue(dash.isLoaded(), "Dashboard should be loaded");
        TradePage trade = dash.openTradePage();
        Assert.assertTrue(trade.isBtcChartVisible(), "BTC chart should be visible on trade page");
        trade.selectBitcoin();
        trade.selectLimitOrder();
        trade.clickBuy();
    }
}
