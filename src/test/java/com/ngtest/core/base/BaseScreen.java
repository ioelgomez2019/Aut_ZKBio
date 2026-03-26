package com.ngtest.core.base;

import com.ngtest.core.config.DriverManager;
import com.ngtest.core.constants.Timeout;
import com.ngtest.core.utils.AlertUtil;
import com.ngtest.core.utils.SwipeUtil;
import com.ngtest.core.utils.WaitUtil;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseScreen {

    protected final AndroidDriver driver;
    protected final WaitUtil waitUtil;
    protected final SwipeUtil swipeUtil;
    protected final AlertUtil alertUtil;

    protected BaseScreen() {
        this.driver = DriverManager.getDriver();
        this.waitUtil = new WaitUtil(driver);
        this.swipeUtil = new SwipeUtil(driver);
        this.alertUtil = new AlertUtil(driver);
    }

    protected Locator locator(String accessibilityId, String resourceId, String uiSelector, String xpath) {
        return new Locator(accessibilityId, resourceId, uiSelector, xpath);
    }

    protected WebElement waitForVisible(Locator locator) {
        return findElement(locator, Timeout.explicitWaitSeconds());
    }

    protected void click(Locator locator) {
        waitForVisible(locator).click();
    }

    protected void type(Locator locator, String value) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String getText(Locator locator) {
        return waitForVisible(locator).getText();
    }

    protected boolean isVisible(Locator locator) {
        return isVisible(locator, Timeout.SHORT_SECONDS);
    }

    protected boolean isVisible(Locator locator, long timeoutSeconds) {
        for (By by : locator.toByPriority()) {
            if (waitUtil.isVisible(by, timeoutSeconds)) {
                return true;
            }
        }
        return false;
    }

    protected void clickIfVisible(Locator locator) {
        clickIfVisible(locator, 0);
    }

    protected boolean clickIfVisible(Locator locator, long timeoutSeconds) {
        for (By by : locator.toByPriority()) {
            boolean visible = timeoutSeconds > 0
                    ? waitUtil.isVisible(by, timeoutSeconds)
                    : !driver.findElements(by).isEmpty();
            if (visible) {
                driver.findElement(by).click();
                return true;
            }
        }
        return false;
    }

    private WebElement findElement(Locator locator, long timeoutSeconds) {
        List<By> byPriority = locator.toByPriority();
        if (byPriority.isEmpty()) {
            throw new IllegalArgumentException("No se definio ninguna estrategia de localizacion");
        }

        long timeoutPerStrategy = Math.max(1, timeoutSeconds / byPriority.size());

        for (By by : byPriority) {
            try {
                return waitUtil.waitForVisible(by, timeoutPerStrategy);
            } catch (TimeoutException ignored) {
                // Se intenta la siguiente estrategia de localizacion
            }
        }

        throw new NoSuchElementException("No se encontro el elemento con ninguna estrategia de localizacion");
    }

    protected static final class Locator {

        private final String accessibilityId;
        private final String resourceId;
        private final String uiSelector;
        private final String xpath;

        private Locator(String accessibilityId, String resourceId, String uiSelector, String xpath) {
            this.accessibilityId = safe(accessibilityId);
            this.resourceId = safe(resourceId);
            this.uiSelector = safe(uiSelector);
            this.xpath = safe(xpath);
        }

        private List<By> toByPriority() {
            List<By> strategies = new ArrayList<>();

            if (!accessibilityId.isBlank()) {
                strategies.add(AppiumBy.accessibilityId(accessibilityId));
            }
            if (!resourceId.isBlank()) {
                strategies.add(AppiumBy.id(resourceId));
            }
            if (!uiSelector.isBlank()) {
                strategies.add(AppiumBy.androidUIAutomator(uiSelector));
            }
            if (!xpath.isBlank()) {
                strategies.add(AppiumBy.xpath(xpath));
            }

            return strategies;
        }

        private static String safe(String value) {
            return value == null ? "" : value.trim();
        }
    }
}
