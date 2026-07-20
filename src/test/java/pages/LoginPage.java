package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(LoginPage.class);

    private By usernameInput = By.id("user-name");
    private By passwordInput = By.id("password");
    private By loginButton   = By.id("login-button");
    private By errorMessage  = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        logger.info("Điền username: " + username);
        type(driver.findElement(usernameInput), username);

        logger.info("Điền password");
        type(driver.findElement(passwordInput), password);

        logger.info("Click nút Login");
        click(driver.findElement(loginButton));
    }

    public void loginAs(String username, String password) {
        logger.info("Login với user: " + username);
        login(username, password);
    }

    public String getErrorMessage() {
        String message = getText(driver.findElement(errorMessage));
        logger.info("Thông báo lỗi login: " + message);
        return message;
    }

    public boolean isLoginPageDisplayed() {
        boolean displayed = isDisplayed(driver.findElement(loginButton));
        logger.info("Login page hiển thị: " + displayed);
        return displayed;
    }
}
