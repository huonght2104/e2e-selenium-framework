package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {
    private WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductNameInCart() {
        return driver.findElement(By.className("inventory_item_name")).getText();
    }

    public void checkout() {
        // Click nút checkout
        driver.findElement(By.id("checkout")).click();

        // Wait until URL changes to checkout-step-one.html
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));
    }
}
