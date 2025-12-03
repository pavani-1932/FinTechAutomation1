package parabankAutomation.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/config/config.properties");
            prop.load(fis);
        } catch (IOException e) {
            System.out.println("❌ Failed to load config.properties: " + e.getMessage());
        }
    }

    public static String getProperty(String key) {
        String value = prop.getProperty(key);
        if (value == null) {
            System.out.println("⚠️ Warning: Key not found in config.properties -> " + key);
        }
        return value;
    }
}
