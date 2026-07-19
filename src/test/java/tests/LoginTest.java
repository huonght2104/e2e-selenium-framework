package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.JsonUtils;
import com.fasterxml.jackson.databind.JsonNode;

public class LoginTest extends BaseTest {

    // DataProvider reads test data from users.json
    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        JsonNode users = JsonUtils.getUsers();
        return new Object[][] {
                { users.get("validUser").get("username").asText(),
                        users.get("validUser").get("password").asText(),
                        "success" },

                { users.get("invalidUser").get("username").asText(),
                        users.get("invalidUser").get("password").asText(),
                        "error" },

                { users.get("lockedUser").get("username").asText(),
                        users.get("lockedUser").get("password").asText(),
                        "locked" }
        };
    }

    // Test using DataProvider
    @Test(dataProvider = "loginData")
    public void testLoginWithData(String username, String password, String expectedResult) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(username, password);

        switch (expectedResult) {
            case "success":
                Assert.assertEquals(driver.getCurrentUrl(),
                        "https://www.saucedemo.com/inventory.html",
                        "Incorrect URL after successful login");
                break;
            case "error":
                Assert.assertEquals(loginPage.getErrorMessage(),
                        "Epic sadface: Username and password do not match any user in this service",
                        "Error message mismatch for invalid login");
                break;
            case "locked":
                Assert.assertEquals(loginPage.getErrorMessage(),
                        "Epic sadface: Sorry, this user has been locked out.",
                        "Error message mismatch for locked user login");
                break;
        }
    }
}
