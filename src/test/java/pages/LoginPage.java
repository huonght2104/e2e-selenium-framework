package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton   = By.id("login-button");
    private By errorMessage  = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        type(driver.findElement(usernameInput), username);
        type(driver.findElement(passwordInput), password);
        click(driver.findElement(loginButton));
    }

    public void loginAs(String username, String password) {
        login(username, password);
    }

    public String getErrorMessage() {
        return getText(driver.findElement(errorMessage));
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(driver.findElement(loginButton));
    }
}
