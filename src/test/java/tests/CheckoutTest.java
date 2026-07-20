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
    public void testAddProductAndCheckout() {
        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs("standard_user", "secret_sauce");

        // Step 2: Add product to cart
        ProductPage productPage = new ProductPage(driver);
        String productName = "Sauce Labs Backpack";
        productPage.addProductToCart(productName);

        // Debug: check cart badge count
        String cartBadge = driver.findElement(By.className("shopping_cart_badge")).getText();
        System.out.println("Cart badge count = " + cartBadge);

        productPage.openCart();

        // Debug: check current URL
        System.out.println("Current URL after openCart = " + driver.getCurrentUrl());

        // Step 3: Verify product in cart
        CartPage cartPage = new CartPage(driver);
        String actualProductName = cartPage.getProductNameInCart();
        Assert.assertEquals(actualProductName, productName, "Product in cart does not match!");

        // Step 4: Checkout
        cartPage.checkout();

        // Debug: check current URL after checkout
        System.out.println("Current URL after checkout = " + driver.getCurrentUrl());

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillInformation("Huong", "Tester", "550000");
        checkoutPage.finishCheckout();

        // Step 5: Verify success message
        String successMessage = checkoutPage.getSuccessMessage();
        Assert.assertEquals(successMessage, "Thank you for your order!", "Checkout success message mismatch!");
    }
}
