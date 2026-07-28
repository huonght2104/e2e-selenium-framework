package base;

import config.ConfigReader;
import drivers.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentHtmlReporter;

public abstract class BaseTest {
    protected WebDriver driver;
    protected ConfigReader config;

    // ExtentReports
    protected static ExtentReports extent;
    protected static ExtentTest test;

    @BeforeSuite(alwaysRun = true)
    public void setupReport() {
        // Khởi tạo ExtentReports, lưu file HTML vào thư mục reports/html-report
        ExtentHtmlReporter htmlReporter = new ExtentHtmlReporter("reports/html-report/extent.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownReport() {
        if (extent != null) {
            extent.flush(); // ghi dữ liệu ra file extent.html
        }
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        // Đọc cấu hình từ file config.properties
        config = ConfigReader.getInstance();

        // Tạo driver theo browser + headless
        driver = DriverFactory.createDriver(config.getBrowser(), config.isHeadless());

        // Mở trang mặc định
        driver.get(config.getBaseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public WebDriver getDriver() {
        return driver;
    }

    public static ExtentTest createTest(String testName) {
        test = extent.createTest(testName);
        return test;
    }
}
