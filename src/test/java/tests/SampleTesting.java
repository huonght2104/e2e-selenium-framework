package tests;

import base.BaseTest;
import org.testng.annotations.Test;

public class SampleTesting extends BaseTest {

    @Test
    public void openFPTWebsite() {
        driver.get("https://fpt.com.vn");
        System.out.println("Đã mở trang FPT thành công!");
    }
}
