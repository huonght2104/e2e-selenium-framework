package tests;

import base.BaseTest;   // thêm import này để nhận BaseTest
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;

public class ProductTest extends BaseTest {

    @Test
    public void testAddSingleProductToCart() {
        // Step 1: Login with valid user
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce"); // dùng đúng method login

        // Step 2: Add product to cart
        ProductPage productPage = new ProductPage(driver);
        String productName = "Sauce Labs Backpack";
        productPage.addProductToCart(productName);
        productPage.openCart();

        // Step 3: Verify product in cart
        CartPage cartPage = new CartPage(driver);
        String actualProductName = cartPage.getProductNameInCart();
        Assert.assertEquals(actualProductName, productName, "Product in cart does not match!");
    }

    @Test
    public void testAddMultipleProductsToCart() {
        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        // Step 2: Add multiple products
        ProductPage productPage = new ProductPage(driver);
        String product1 = "Sauce Labs Backpack";
        String product2 = "Sauce Labs Bike Light";

        productPage.addProductToCart(product1);
        productPage.addProductToCart(product2);
        productPage.openCart();

        // Step 3: Verify both products are in cart
        CartPage cartPage = new CartPage(driver);
        String cartContents = driver.getPageSource(); // simple way to check
        Assert.assertTrue(cartContents.contains(product1), "Cart does not contain " + product1);
        Assert.assertTrue(cartContents.contains(product2), "Cart does not contain " + product2);
    }
}
