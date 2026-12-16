package config;

import java.util.Properties;
import java.io.InputStream;
import java.util.Properties;

public class configManager {

    private static final Properties properties =
            new Properties();

    static {

        String env = System.getProperty("env", "qa");

        String filePath = "config/" + env + ".properties";

        try (InputStream input =
                     configManager.class
                             .getClassLoader()
                             .getResourceAsStream(filePath)) {

            if (input == null) {
                throw new RuntimeException(
                        "Configuration file not found: "
                                + filePath
                );
            }

            properties.load(input);

            System.out.println(
                    "Loaded environment: " + env
            );

        } catch (Exception e) {

            throw new RuntimeException(
                    "Unable to load configuration", e
            );
        }
    }

    public static String get(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new RuntimeException(
                    "Missing configuration: " + key
            );
        }

        return value;
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
}

