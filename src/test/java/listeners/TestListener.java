package listeners;

import base.BaseTest;   // 👈 import đúng package
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        // Lấy driver từ test class
        Object testClass = result.getInstance();
        WebDriver driver = ((BaseTest) testClass).getDriver();

        // Chụp screenshot
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Tạo thư mục nếu chưa có
        File destDir = new File("reports/screenshots");
        if (!destDir.exists()) {
            destDir.mkdirs();
        }

        // Lưu file vào thư mục reports/screenshots
        try {
            FileUtils.copyFile(screenshot,
                    new File(destDir, result.getName() + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
