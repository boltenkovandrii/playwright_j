package com.prestashop.test.data;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
public final class Texts {

    private static final String RESOURCE_PATTERN = "texts/%s.properties";
    private static final Map<String, Map<String, String>> CACHE = new ConcurrentHashMap<>();

    private Texts() {
    }

    public static String get(String locale, String key) {
        String normalizedLocale = locale == null ? "en" : locale;
        Map<String, String> translations = CACHE.computeIfAbsent(normalizedLocale, Texts::load);

        String value = translations.get(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing translation for " + normalizedLocale + ": " + key);
        }

        return value;
    }

    private static Map<String, String> load(String locale) {
        String resourceName = RESOURCE_PATTERN.formatted(locale);
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();

//        if (classLoader == null) {
//            classLoader = Texts.class.getClassLoader();
//        }

        try (InputStream stream = classLoader.getResourceAsStream(resourceName)) {
            if (stream == null) {
                throw new IllegalArgumentException("Missing translation resource for " + locale);
            }

            Properties properties = new Properties();
            properties.load(new InputStreamReader(stream, StandardCharsets.UTF_8));

            Map<String, String> translations = new HashMap<>();
            properties.forEach((key, value) -> translations.put(key.toString(), value.toString()));

            return Map.copyOf(translations);

        } catch (IOException exception) {
            throw new UncheckedIOException("Unable to load translations for " + locale, exception);
        }
    }
}
