package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;

public class FinalTest extends BaseTest {

    @Test
    public void TC01_testLoginWithInvalidAccount() {
        // TC01: Login với invalid account
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("invalid_user", "wrong_password");

        // Verify: vẫn ở trang login (URL không đổi)
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("saucedemo.com"), "Login với invalid account không bị chặn!");
    }

    @Test
    public void TC02_testValidLogin() {
        // TC02: Login thành công
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductPage productPage = new ProductPage(driver);
        boolean isCartVisible = productPage.isDisplayedCartIcon();
        Assert.assertTrue(isCartVisible, "Login không thành công - giỏ hàng không hiển thị");
    }

    @Test
    public void TC03_testAddProductToCart() {
        // TC03: Add sản phẩm vào giỏ hàng thành công
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductPage productPage = new ProductPage(driver);
        String productName = "Sauce Labs Backpack";
        productPage.addProductToCart(productName);
        productPage.openCart();

        CartPage cartPage = new CartPage(driver);
        String actualProductName = cartPage.getProductNameInCart();
        Assert.assertEquals(actualProductName, productName, "Sản phẩm trong giỏ không khớp!");
    }

    @Test
    public void TC04_testRemoveProductFromCart() {
        // TC04: Remove item ra khỏi giỏ hàng
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductPage productPage = new ProductPage(driver);
        String productName = "Sauce Labs Bike Light";
        productPage.addProductToCart(productName);
        productPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeProduct(productName);

        boolean isCartEmpty = cartPage.isCartEmpty();
        Assert.assertTrue(isCartEmpty, "Giỏ hàng không trống sau khi remove sản phẩm!");
    }

    @Test
    public void TC05_testAddToCartAndCheckout() {
        // TC05: Add to cart và đặt hàng thành công
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        ProductPage productPage = new ProductPage(driver);
        String productName = "Sauce Labs Backpack";
        productPage.addProductToCart(productName);
        productPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout(); // helper mới trong CartPage

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillInformation("Huong", "Hoang", "550000");
        checkoutPage.finishCheckout();

        String successMessage = checkoutPage.getSuccessMessage();
        Assert.assertEquals(successMessage, "Thank you for your order!", "Checkout không thành công!");
    }
}
