package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    // Load config ONLY ONCE (static block)
    static {
        try {
            FileInputStream fis = new FileInputStream(
                    System.getProperty("user.dir") + "/src/test/resources/config.properties"
            );

            properties = new Properties();
            properties.load(fis);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties file", e);
        }
    }

    // =========================
    // GENERIC METHOD (BEST PRACTICE)
    // =========================
    public static String getProperty(String key) {
        String value = properties.getProperty(key);

        if (value == null) {
            throw new RuntimeException("Property not found: " + key);
        }
        return value;
    }

    // =========================
    // SPECIFIC METHODS (USED IN FRAMEWORK)
    // =========================
    public static String getUrl() {
        return getProperty("url");
    }

    public static String getBrowser() {
        return getProperty("browser");
    }

    public static String getEnvironment() {
        return getProperty("env");
    }
}