package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void testCheckoutFlow() {
        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Step 2: Add product
        ProductPage productPage = new ProductPage(driver);
        String productName = "Sauce Labs Backpack";
        productPage.addProductToCart(productName);
        productPage.openCart();

        // Step 3: Go to checkout
        CartPage cartPage = new CartPage(driver);
        driver.findElement(By.id("checkout")).click(); // click nút Checkout

        // Step 4: Fill checkout info
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillInformation("Huong", "Nguyen", "550000");

        // Step 5: Finish checkout
        checkoutPage.finishCheckout();

        // Step 6: Verify success message
        String successMessage = checkoutPage.getSuccessMessage();
        Assert.assertEquals(successMessage, "Thank you for your order!", "Checkout không thành công!");
    }
}
