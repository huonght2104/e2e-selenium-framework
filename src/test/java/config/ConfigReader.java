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

    // Lấy environment từ file config.properties
    public Environment getEnvironment() {
        String env = properties.getProperty("environment", "QA").toUpperCase();
        return Environment.valueOf(env);
    }

    // Lấy baseUrl theo environment
    public String getBaseUrl() {
        Environment env = getEnvironment();
        switch (env) {
            case DEV:
                return properties.getProperty("baseUrl.dev", "http://localhost:8080/");
            case QA:
                return properties.getProperty("baseUrl.qa", "https://www.saucedemo.com/");
            case STAGING:
                return properties.getProperty("baseUrl.staging", "https://staging.saucedemo.com/");
            default:
                return "https://www.saucedemo.com/";
        }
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
