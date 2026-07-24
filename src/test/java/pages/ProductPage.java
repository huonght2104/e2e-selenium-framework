package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ProductPage extends BasePage {
    private static final Logger logger = LogManager.getLogger(ProductPage.class);

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // Add sản phẩm vào giỏ theo tên
    public void addProductToCart(String productName) {
        logger.info("Add sản phẩm: " + productName);
        By addButton = By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button");
        driver.findElement(addButton).click();
    }

    // Mở giỏ hàng
    public void openCart() {
        logger.info("Mở giỏ hàng");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Click icon giỏ hàng
        wait.until(ExpectedConditions.elementToBeClickable(By.className("shopping_cart_link"))).click();
        // Chờ URL đổi sang cart.html
        wait.until(ExpectedConditions.urlContains("cart.html"));
    }

    // Kiểm tra icon giỏ hàng hiển thị
    public boolean isDisplayedCartIcon() {
        logger.info("Kiểm tra icon giỏ hàng hiển thị");
        return driver.findElement(By.className("shopping_cart_link")).isDisplayed();
    }
}
