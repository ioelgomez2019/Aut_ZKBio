package com.ngtest.core.config;

import io.appium.java_client.android.options.UiAutomator2Options;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public final class AppiumConfig {

    private AppiumConfig() {
    }

    public static UiAutomator2Options buildAndroidOptions() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(EnvironmentConfig.get("platform.name"))
                .setAutomationName(EnvironmentConfig.get("automation.name"))
                .setDeviceName(EnvironmentConfig.get("device.name"))
                .setAppPackage(EnvironmentConfig.get("app.package"))
                .setAppActivity(EnvironmentConfig.get("app.activity"))
                .setNoReset(Boolean.parseBoolean(EnvironmentConfig.getOrDefault("app.no.reset", "true")));

        options.setCapability("adbExecTimeout", 120000);
        options.setCapability("uiautomator2ServerLaunchTimeout", 120000);
        options.setCapability("uiautomator2ServerInstallTimeout", 120000);
        options.setCapability("androidInstallTimeout", 120000);
        options.setCapability("newCommandTimeout", 180);

        String platformVersion = EnvironmentConfig.getOptional("platform.version");
        if (!platformVersion.isBlank()) {
            options.setPlatformVersion(platformVersion);
        }

        String udid = EnvironmentConfig.getOptional("device.udid");
        if (!udid.isBlank()) {
            options.setUdid(udid);
        }

        String appPath = EnvironmentConfig.getOptional("app.path");
        if (!appPath.isBlank()) {
            options.setApp(appPath);
        }

        return options;
    }

    public static URL getServerUrl() {
        try {
            return URI.create(EnvironmentConfig.get("appium.server.url")).toURL();
        } catch (MalformedURLException | IllegalArgumentException exception) {
            throw new IllegalStateException("La URL del servidor Appium no es valida", exception);
        }
    }
}
