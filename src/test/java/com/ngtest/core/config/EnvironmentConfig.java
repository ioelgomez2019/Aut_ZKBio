package com.ngtest.core.config;

import java.io.InputStream;
import java.util.Properties;

public final class EnvironmentConfig {

    private static final String CONFIG_PATH = "config/environment.config";
    private static final Properties PROPERTIES = new Properties();

    static {
        loadProperties();
    }

    private EnvironmentConfig() {
    }

    private static void loadProperties() {
        try (InputStream inputStream = EnvironmentConfig.class.getClassLoader().getResourceAsStream(CONFIG_PATH)) {
            if (inputStream == null) {
                throw new IllegalStateException("No se encontro el archivo de configuracion: " + CONFIG_PATH);
            }
            PROPERTIES.load(inputStream);
        } catch (Exception exception) {
            throw new RuntimeException("No se pudo cargar la configuracion de pruebas", exception);
        }
    }

    public static String get(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("No existe configuracion para la clave: " + key);
        }
        return value.trim();
    }

    public static String getOrDefault(String key, String defaultValue) {
        String value = PROPERTIES.getProperty(key);
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return value.trim();
    }

    public static String getOptional(String key) {
        String value = PROPERTIES.getProperty(key);
        if (value == null) {
            return "";
        }
        return value.trim();
    }
}
