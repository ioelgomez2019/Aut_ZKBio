package com.ngtest.core.screens.login;

import com.ngtest.core.config.DriverManager;
import com.ngtest.core.hooks.ScenarioContext;

import java.util.function.Supplier;

public class LoginActions {

    public static final String LOGIN_DATA_KEY = "loginData";
    public static final String INITIAL_FLOW_DONE_KEY = "initialLoginFlowDone";
    private static final long ALERT_WAIT_SECONDS = 12;
    private static final int INSTRUMENTATION_RECOVERY_ATTEMPTS = 2;

    private final ScenarioContext scenarioContext;
    private LoginScreen loginScreen;

    public LoginActions(ScenarioContext scenarioContext) {
        this.scenarioContext = scenarioContext;
        this.loginScreen = new LoginScreen();
    }

    public void openAppAndNavigateToLogin() {
        executeWithInstrumentationRecovery(() -> {
            failIfStartupErrorIsVisible();
            loginScreen.openLoginFlow();
            failIfStartupErrorIsVisible();
            return null;
        });
    }

    public void resolveInitialPermissions() {
        boolean initialFlowDone = executeWithInstrumentationRecovery(loginScreen::completeInitialPermissionsAndContinue);
        scenarioContext.set(INITIAL_FLOW_DONE_KEY, initialFlowDone);
        failIfStartupErrorIsVisible();
    }

    public void clickStartSessionButton() {
        executeWithInstrumentationRecovery(() -> {
            failIfStartupErrorIsVisible();
            loginScreen.clickStartSessionButton();
            return null;
        });
    }

    public void enterCredentials(String dni, String password) {
        LoginData loginData = getOrCreateLoginData();
        loginData.setDni(dni);
        loginData.setPassword(password);

        executeWithInstrumentationRecovery(() -> {
            failIfStartupErrorIsVisible();
            loginScreen.enterCredentials(dni, password);
            return null;
        });
    }

    public void clickFinalLoginButton() {
        executeWithInstrumentationRecovery(() -> {
            failIfStartupErrorIsVisible();
            loginScreen.clickFinalLoginButton();
            return null;
        });
    }

    public boolean wasInitialFlowCompleted() {
        Boolean initialFlowDone = scenarioContext.get(INITIAL_FLOW_DONE_KEY, Boolean.class);
        return Boolean.TRUE.equals(initialFlowDone);
    }

    public void enterDni(String dni) {
        LoginData loginData = getOrCreateLoginData();
        loginData.setDni(dni);
        executeWithInstrumentationRecovery(() -> {
            loginScreen.enterDni(dni);
            return null;
        });
    }

    public String getEnteredDni() {
        return executeWithInstrumentationRecovery(loginScreen::getEnteredDni);
    }

    public void setPassword(String password) {
        LoginData loginData = getOrCreateLoginData();
        loginData.setPassword(password);
    }

    public void submitCredentials() {
        LoginData loginData = getOrCreateLoginData();
        executeWithInstrumentationRecovery(() -> {
            loginScreen.continueAfterDni();
            loginScreen.enterPassword(loginData.getPassword());
            loginScreen.tapLoginButton();
            return null;
        });
    }

    public boolean isUserOnHome() {
        return executeWithInstrumentationRecovery(loginScreen::isHomeVisible);
    }

    public void waitForInitialAlertWindow() {
        // Espera corta previa a cierre de popups/alertas de arranque de AppClientes.
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("La espera de alerta inicial fue interrumpida", interruptedException);
        }
    }

    public boolean closeInitialAlertWithXIfPresent() {
        return executeWithInstrumentationRecovery(() -> loginScreen.closeInitialAlertWithX(ALERT_WAIT_SECONDS));
    }

    private void failIfStartupErrorIsVisible() {
        if (loginScreen.isStartupUnexpectedErrorVisible()) {
            String errorText = loginScreen.getStartupUnexpectedErrorText();
            throw new AssertionError("Se detecto error al iniciar AppClientes: " + errorText);
        }
    }

    private LoginData getOrCreateLoginData() {
        LoginData loginData = scenarioContext.get(LOGIN_DATA_KEY, LoginData.class);
        if (loginData == null) {
            loginData = new LoginData();
            scenarioContext.set(LOGIN_DATA_KEY, loginData);
        }
        return loginData;
    }

    private <T> T executeWithInstrumentationRecovery(Supplier<T> action) {
        RuntimeException lastException = null;

        for (int attempt = 1; attempt <= INSTRUMENTATION_RECOVERY_ATTEMPTS; attempt++) {
            try {
                return action.get();
            } catch (RuntimeException exception) {
                lastException = exception;
                boolean canRecover = DriverManager.isUiAutomator2InstrumentationError(exception)
                        && attempt < INSTRUMENTATION_RECOVERY_ATTEMPTS;
                if (!canRecover) {
                    throw exception;
                }
                DriverManager.restartDriver();
                loginScreen = new LoginScreen();
            }
        }

        throw lastException == null
                ? new IllegalStateException("Fallo inesperado durante recuperacion de UiAutomator2")
                : lastException;
    }
}
