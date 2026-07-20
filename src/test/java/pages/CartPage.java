package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {
    private static final Logger logger = LogManager.getLogger(CartPage.class);
    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Lấy tên sản phẩm trong giỏ
    public String getProductNameInCart() {
        String productName = driver.findElement(By.className("inventory_item_name")).getText();
        logger.info("Sản phẩm trong giỏ: " + productName);
        return productName;
    }

    // Thực hiện checkout
    public void checkout() {
        logger.info("Click nút Checkout");
        driver.findElement(By.id("checkout")).click();

        logger.info("Chờ chuyển hướng tới trang checkout-step-one.html");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
        logger.info("Đã chuyển tới trang checkout-step-one.html");
    }
}
