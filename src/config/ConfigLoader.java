package config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static Properties properties = new Properties();

    static {

        try {

            InputStream input =
                ConfigLoader.class
                .getClassLoader()
                .getResourceAsStream("config.properties");

            if (input == null) {
                System.out.println("No se encontró config.properties");
                
            }

            properties.load(input);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String getDBUrl() {
        return properties.getProperty("db.url");
    }

    public static String getDBUser() {
        return properties.getProperty("db.user");
    }

    public static String getDBPassword() {
        return properties.getProperty("db.password");
    }
}