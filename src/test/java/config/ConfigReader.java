package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static ConfigReader instance;
    private Properties properties;

    private ConfigReader() {
        properties = new Properties();
        try {
            // Đọc file config.properties từ thư mục resources
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    // Lấy browser (chrome, firefox, edge)
    public String getBrowser() {
        return properties.getProperty("browser", "chrome");
    }

    // Có chạy headless hay không
    public boolean isHeadless() {
        return Boolean.parseBoolean(properties.getProperty("headless", "false"));
    }

    // Lấy baseUrl theo môi trường (mặc định QA)
    public String getBaseUrl() {
        return properties.getProperty("baseUrl.qa", "https://www.google.com");
    }

    // Lấy timeout (số giây chờ mặc định cho explicit wait)
    public int getTimeout() {
        return Integer.parseInt(properties.getProperty("timeout", "10"));
    }

    // Lấy số lần retry test khi fail
    public int getRetryCount() {
        return Integer.parseInt(properties.getProperty("retryCount", "1"));
    }
}
