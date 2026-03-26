package com.ngtest.core.config;

import com.ngtest.core.constants.Timeout;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriverException;

import java.time.Duration;

public final class DriverManager {

    private static final ThreadLocal<AndroidDriver> DRIVER = new ThreadLocal<>();
    private static final long APP_FOREGROUND_WAIT_SECONDS = 12;

    private DriverManager() {
    }

    public static void startDriver() {
        if (DRIVER.get() != null) {
            return;
        }

        AndroidDriver driver = new AndroidDriver(
                AppiumConfig.getServerUrl(),
                AppiumConfig.buildAndroidOptions()
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Timeout.implicitWaitSeconds()));
        ensureAppLaunched(driver);
        DRIVER.set(driver);
    }

    public static AndroidDriver getDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("El driver no ha sido inicializado");
        }
        return driver;
    }

    public static AndroidDriver getDriverOrNull() {
        return DRIVER.get();
    }

    public static void quitDriver() {
        AndroidDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }

    public static void restartDriver() {
        quitDriver();
        startDriver();
    }

    public static boolean isUiAutomator2InstrumentationError(Throwable throwable) {
        if (throwable == null) {
            return false;
        }
        if (!(throwable instanceof WebDriverException)) {
            return false;
        }

        String message = throwable.getMessage();
        if (message == null || message.isBlank()) {
            return false;
        }

        String normalized = message.toLowerCase();
        return normalized.contains("instrumentation process is not running")
                || normalized.contains("cannot be proxied to uiautomator2 server")
                || normalized.contains("uiautomator2 server has died")
                || normalized.contains("socket hang up");
    }

    private static void ensureAppLaunched(AndroidDriver driver) {
        String expectedPackage = EnvironmentConfig.get("app.package");
        driver.activateApp(expectedPackage);

        long deadlineMillis = System.currentTimeMillis() + (APP_FOREGROUND_WAIT_SECONDS * 1000);
        while (System.currentTimeMillis() < deadlineMillis) {
            String currentPackage = driver.getCurrentPackage();
            if (expectedPackage.equals(currentPackage)) {
                return;
            }
            pause(500);
        }

        String currentPackage = driver.getCurrentPackage();
        throw new IllegalStateException(
                "No se pudo abrir AppClientes en foreground. Esperado package: "
                        + expectedPackage + ", package actual: " + currentPackage
        );
    }

    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("La espera de arranque de la app fue interrumpida", interruptedException);
        }
    }
}
