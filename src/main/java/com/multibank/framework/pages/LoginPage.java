/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.framework.pages;

import com.multibank.framework.base.BasePage;
import org.openqa.selenium.By;

/*
 * This class represents the login page.
 */
public class LoginPage extends BasePage {

    private By emailInput = By.name("email");
    private By passwordInput = By.name("password");
    private By loginTitle = By.xpath("//span[text()='Log In']");
    private By loginButton = By.xpath("//button[.//span[text()='Log In'] or contains(., 'Log In')]");

    public LoginPage() {
        super();
    }

    public boolean isLoginTitleVisible() {
        return isVisible(loginTitle);
    }

    public void enterEmail(String email) {
        type(emailInput, email);
    }

    public void enterPassword(String pwd) {
        type(passwordInput, pwd);
    }

    public void clickLogin() {
        click(loginButton);
    }
}
