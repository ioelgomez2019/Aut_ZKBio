package com.ngtest.core.utils;

import com.ngtest.core.constants.Timeout;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtil {

    private final AndroidDriver driver;

    public WaitUtil(AndroidDriver driver) {
        this.driver = driver;
    }

    public WebElement waitForVisible(By locator) {
        return waitForVisible(locator, Timeout.explicitWaitSeconds());
    }

    public WebElement waitForVisible(By locator, long timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(Timeout.POLLING_MILLIS))
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return waitForClickable(locator, Timeout.explicitWaitSeconds());
    }

    public WebElement waitForClickable(By locator, long timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(Timeout.POLLING_MILLIS))
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean waitForGone(By locator) {
        return waitForGone(locator, Timeout.explicitWaitSeconds());
    }

    public boolean waitForGone(By locator, long timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(Timeout.POLLING_MILLIS))
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public boolean isVisible(By locator, long timeoutSeconds) {
        try {
            waitForVisible(locator, timeoutSeconds);
            return true;
        } catch (TimeoutException exception) {
            return false;
        }
    }
}
