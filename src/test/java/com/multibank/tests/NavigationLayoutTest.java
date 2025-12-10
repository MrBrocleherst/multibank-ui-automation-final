/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.tests;

import com.multibank.framework.pages.DashboardPage;
import com.multibank.framework.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

/*
 * This test checks if the top navigation is visible on the dashboard page.
 */
@Listeners({ com.multibank.framework.listeners.TestListener.class })
public class NavigationLayoutTest extends BaseTest {

    @Test
    public void testTopNavigationVisible() {
        LoginPage login = new LoginPage();
        try {
            if (login.isLoginTitleVisible()) {
                // leave as-is
            }
        } catch (Exception ignored) { }

        DashboardPage dash = new DashboardPage();
        Assert.assertTrue(dash.isLoaded(), "Top navigation should be visible");
    }
}
