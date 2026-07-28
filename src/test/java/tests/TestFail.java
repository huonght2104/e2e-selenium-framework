package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestFail extends BaseTest {

    @Test
    public void TC01_Failed() {
        test = BaseTest.createTest("TC01_testFailExample");
        test.info("Bắt đầu test fail demo");

        // deliberately fail
        String actualTitle = driver.getTitle();
        test.info("Lấy title hiện tại: " + actualTitle);

        // So sánh sai để tạo fail
        Assert.assertEquals(actualTitle, "Trang Không Tồn Tại", "Title không khớp!");
        test.pass("TC01 passed (nếu khớp)");
    }

    @Test
    public void TC02_Failed() {
        test = BaseTest.createTest("TC02_testAnotherFail");
        test.info("Test fail thứ 2");

        // deliberately fail
        String currentUrl = driver.getCurrentUrl();
        test.info("URL hiện tại: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("wrongpage.html"), "URL không chứa wrongpage.html!");
        test.pass("TC02 passed (nếu khớp)");
    }
}
