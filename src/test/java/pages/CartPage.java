package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(CartPage.class);

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // Lấy tên sản phẩm đầu tiên trong giỏ
    public String getProductNameInCart() {
        logger.info("Lấy tên sản phẩm trong giỏ hàng");
        return driver.findElement(By.className("inventory_item_name")).getText();
    }

    // Remove sản phẩm khỏi giỏ theo tên
    public void removeProduct(String productName) {
        logger.info("Remove sản phẩm: " + productName);
        By removeButton = By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='cart_item']//button");
        driver.findElement(removeButton).click();
        // Chờ sản phẩm biến mất khỏi giỏ
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[text()='" + productName+"']")));
        logger.info("Đã remove sản phẩm: " + productName);
    }

    // Kiểm tra giỏ hàng trống
    public boolean isCartEmpty() {
        logger.info("Kiểm tra giỏ hàng trống");
        return driver.findElements(By.className("cart_item")).isEmpty();
    }

    // Đi tới trang Checkout
    public void proceedToCheckout() {
        logger.info("Click nút Checkout để sang trang nhập thông tin");
        driver.findElement(By.id("checkout")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("checkout-step-one.html"));
    }
}
