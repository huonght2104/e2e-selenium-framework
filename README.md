# E2E Selenium Framework

## 📖 Giới thiệu
Đây là project khung (framework) dùng để viết và chạy các bài kiểm thử tự động End-to-End (E2E) với **Selenium** và **TestNG**.  
Framework được thiết kế theo mô hình **Page Object Model (POM)**, dễ mở rộng, dễ bảo trì và có thể tích hợp với CI/CD.

---

## ⚙️ Yêu cầu môi trường
- **JDK 17** (đã cài đặt và cấu hình biến môi trường JAVA_HOME)
- **Maven** (đã cài đặt và cấu hình biến môi trường PATH)
- **IntelliJ IDEA** hoặc IDE bất kỳ hỗ trợ Maven

---

## 📂 Cấu trúc project
e2e-selenium-framework/
│   pom.xml              # Quản lý dependencies
│   testng.xml           # Cấu hình suite và test
│   README.md            # Hướng dẫn sử dụng project
│
└───src/test/java/
├───base/            # BaseTest, BasePage
├───config/          # ConfigReader, Environment
├───drivers/         # DriverFactory
├───pages/           # Các Page Object (LoginPage, ProductPage...)
├───tests/           # Các class test (LoginTest, ProductTest...)
├───utils/           # Tiện ích (WaitUtils, ScreenshotUtils...)
├───listeners/       # TestNG listeners (TestListener)
└───src/test/resources/  # File cấu hình, test data, log4j2.xml
