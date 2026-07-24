package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CheckoutPage {
    private static final Logger logger = LogManager.getLogger(CheckoutPage.class);
    private WebDriver driver;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Điền thông tin checkout
    public void fillInformation(String firstName, String lastName, String postalCode) {
        logger.info("Điền thông tin checkout: " + firstName + " " + lastName + ", PostalCode: " + postalCode);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Chờ field first-name xuất hiện rồi nhập
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name"))).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("last-name"))).sendKeys(lastName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("postal-code"))).sendKeys(postalCode);

        logger.info("Click nút Continue");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("continue"))).click();
    }

    // Hoàn tất checkout
    public void finishCheckout() {
        logger.info("Click nút Finish để hoàn tất checkout");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(By.id("finish"))).click();
        logger.info("Checkout đã hoàn tất");
    }

    // Lấy thông báo thành công
    public String getSuccessMessage() {
        logger.info("Lấy thông báo thành công sau khi checkout");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("complete-header"))).getText();
    }
}
