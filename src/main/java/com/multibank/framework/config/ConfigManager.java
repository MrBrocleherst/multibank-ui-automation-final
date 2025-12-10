/*
  Test Assignment for Company MultiBank.io
  Author: Edem Seitasanov
  Watermark: Not for distribution
*/
package com.multibank.framework.config;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
    private static Properties props = new Properties();

    static {
        try (InputStream in = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            props.load(in);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static String getBrowser() {
        return System.getProperty("browser", get("browser"));
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", get("headless")));
    }

    public static int getDefaultTimeout() {
        return Integer.parseInt(System.getProperty("default.timeout", get("default.timeout")));
    }
}
