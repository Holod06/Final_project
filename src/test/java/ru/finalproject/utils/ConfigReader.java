package ru.finalproject.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Централизованное чтение конфигурации.
 * Значения берутся из config.properties, но любое можно переопределить
 * системным свойством, например: mvn test -Dbase.url=https://my-stand.ru
 */
public final class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream is = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (is != null) {
                PROPERTIES.load(is);
            }
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать config.properties", e);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        return System.getProperty(key, PROPERTIES.getProperty(key));
    }

    public static String get(String key, String defaultValue) {
        String value = get(key);
        return value != null ? value : defaultValue;
    }

    // --- Удобные геттеры под ключевые параметры ---

    public static String baseUrl() {
        return get("base.url");
    }

    public static String apiBaseUrl() {
        return get("api.base.url", baseUrl());
    }

    public static String browser() {
        return get("selenide.browser", "chrome");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("selenide.headless", "true"));
    }

    public static long timeout() {
        return Long.parseLong(get("selenide.timeout", "8000"));
    }
}
