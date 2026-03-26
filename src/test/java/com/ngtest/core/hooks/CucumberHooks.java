package com.ngtest.core.hooks;

import com.ngtest.core.config.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class CucumberHooks {

    private final ScenarioContext scenarioContext;

    public CucumberHooks(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
    }

    @Before(order = 0)
    public void setUp() {
        DriverManager.startDriver();
    }

    @After(order = 100)
    public void tearDown(Scenario scenario) {
        takeScreenshotOnFailure(scenario);
        DriverManager.quitDriver();
        scenarioContext.clear();
    }

    private void takeScreenshotOnFailure(Scenario scenario) {
        if (!scenario.isFailed()) {
            return;
        }

        AndroidDriver driver = DriverManager.getDriverOrNull();
        if (driver == null) {
            return;
        }

        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "failure-screenshot");
        } catch (Exception exception) {
            scenario.log("No se pudo tomar screenshot al fallar: " + exception.getMessage());
        }
    }
}
