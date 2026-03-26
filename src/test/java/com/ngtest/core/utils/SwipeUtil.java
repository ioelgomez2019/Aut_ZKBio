package com.ngtest.core.utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.Dimension;

import java.util.HashMap;
import java.util.Map;

public class SwipeUtil {

    private final AndroidDriver driver;

    public SwipeUtil(AndroidDriver driver) {
        this.driver = driver;
    }

    public void swipeUp() {
        swipe("up", 0.75);
    }

    public void swipeDown() {
        swipe("down", 0.75);
    }

    public void scrollTo(String textContains) {
        String safeText = textContains.replace("\"", "\\\"");
        String uiSelector = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().textContains(\"" + safeText + "\"))";
        driver.findElement(AppiumBy.androidUIAutomator(uiSelector));
    }

    private void swipe(String direction, double percent) {
        Dimension size = driver.manage().window().getSize();
        Map<String, Object> swipeArgs = new HashMap<>();
        swipeArgs.put("left", 0);
        swipeArgs.put("top", 0);
        swipeArgs.put("width", size.getWidth());
        swipeArgs.put("height", size.getHeight());
        swipeArgs.put("direction", direction);
        swipeArgs.put("percent", percent);
        driver.executeScript("mobile: swipeGesture", swipeArgs);
    }
}
