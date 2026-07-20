package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ProductPage extends BasePage {

    private static final Logger logger = LogManager.getLogger(ProductPage.class);

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // Thêm sản phẩm vào giỏ
    public void addProductToCart(String productName) {
        logger.info("Thêm sản phẩm vào giỏ: " + productName);
        By addButton = By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button");
        click(driver.findElement(addButton));
        logger.info("Đã click nút Add to Cart cho sản phẩm: " + productName);
    }

    // Mở giỏ hàng
    public void openCart() {
        logger.info("Mở giỏ hàng từ ProductPage");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement cartIcon = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("shopping_cart_link")));

        // Scroll tới icon cart để chắc chắn nó hiển thị
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cartIcon);
        logger.info("Đã scroll tới icon giỏ hàng");

        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
        logger.info("Đã click icon giỏ hàng");

        // Chờ URL đổi sang cart.html
        wait.until(ExpectedConditions.urlContains("cart.html"));
        logger.info("Đã chuyển tới trang cart.html");
    }
}
