package com.ngtest.core.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;

public class AlertUtil {

    private static final By NATIVE_ALLOW_BUTTON = By.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button");
    private static final By NATIVE_DENY_BUTTON = By.id("com.android.permissioncontroller:id/permission_deny_button");

    private final AndroidDriver driver;

    public AlertUtil(AndroidDriver driver) {
        this.driver = driver;
    }

    public boolean acceptAlertIfPresent() {
        try {
            driver.switchTo().alert().accept();
            return true;
        } catch (NoAlertPresentException exception) {
            return false;
        }
    }

    public boolean dismissAlertIfPresent() {
        try {
            driver.switchTo().alert().dismiss();
            return true;
        } catch (NoAlertPresentException exception) {
            return false;
        }
    }

    public boolean tapNativeAllowIfVisible() {
        return clickIfPresent(NATIVE_ALLOW_BUTTON);
    }

    public boolean tapNativeDenyIfVisible() {
        return clickIfPresent(NATIVE_DENY_BUTTON);
    }

    private boolean clickIfPresent(By locator) {
        if (driver.findElements(locator).isEmpty()) {
            return false;
        }
        driver.findElement(locator).click();
        return true;
    }
}
