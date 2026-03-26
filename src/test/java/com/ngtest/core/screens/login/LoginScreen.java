package com.ngtest.core.screens.login;

import com.ngtest.core.base.BaseScreen;
import com.ngtest.core.config.EnvironmentConfig;
import org.openqa.selenium.WebElement;

import java.text.Normalizer;
import java.util.Locale;

public class LoginScreen extends BaseScreen {

    private static final long STARTUP_ERROR_WAIT_SECONDS = 5;
    private static final long WELCOME_FLOW_WAIT_SECONDS = 10;
    private static final long MAX_OPTIONAL_PERMISSIONS_FLOW_SECONDS = 10;
    private static final long PERMISSION_POLL_SECONDS = 1;
    private static final long PERMISSION_ACTION_WAIT_SECONDS = 2;
    private static final long FINAL_CONTINUE_WAIT_SECONDS = 10;
    private static final long APP_READY_WAIT_SECONDS = 8;
    private static final long LOGIN_BUTTON_WAIT_SECONDS = 12;
    private static final String LOCATION_PERMISSION_FRAGMENT = "acceda a la ubicacion de este dispositivo";
    private static final String NOTIFICATION_PERMISSION_FRAGMENT = "te envie notificaciones";

    private final Locator welcomeRegisterButton = locatorFromPrefix("locator.login.welcome.register");
    private final Locator optionalPermissionAllowButton = locatorFromPrefix("locator.login.permission.allow");
    private final Locator permissionMessageLabel = locatorFromPrefix("locator.permission.message");
    private final Locator locationAllowWhileInUseButton = locatorFromPrefix("locator.permission.location.allow");
    private final Locator notificationAllowButton = locatorFromPrefix("locator.permission.notifications.allow");
    private final Locator initialFlowContinueButton = locatorFromPrefix("locator.login.initial.continue");
    private final Locator appReadyLosAndesLabel = locatorFromPrefix("locator.app.ready.losandes");
    private final Locator startSessionButton = locatorFromPrefix("locator.login.appClientes.startSession");
    private final Locator appClientesDniInput = locatorFromPrefix("locator.login.appClientes.dniInput");
    private final Locator appClientesPasswordInput = locatorFromPrefix("locator.login.appClientes.passwordInput");
    private final Locator appClientesFinalSessionButton = locatorFromPrefix("locator.login.appClientes.finalSession");
    private final Locator dniField = locatorFromPrefix("locator.login.dni.field");
    private final Locator continueButton = locatorFromPrefix("locator.login.continue.button");
    private final Locator passwordField = locatorFromPrefix("locator.login.password.field");
    private final Locator loginButton = locatorFromPrefix("locator.login.submit.button");
    private final Locator homeIdentifier = locatorFromPrefix("locator.login.home.identifier");
    private final Locator appAlertCloseXButton = locatorFromPrefix("locator.alert.initial.close");
    private final Locator startupUnexpectedErrorText = locatorFromPrefix("locator.app.start.error");

    public void openLoginFlow() {
        // En algunos builds la app entra directo al flujo de permisos/login sin mostrar este boton.
        clickIfVisible(welcomeRegisterButton, WELCOME_FLOW_WAIT_SECONDS);
    }

    public boolean completeInitialPermissionsAndContinue() {
        resolveOptionalPermissionsWithinLimit();

        boolean continueClicked = clickIfVisible(initialFlowContinueButton, FINAL_CONTINUE_WAIT_SECONDS);
        if (continueClicked) {
            return true;
        }

        if (isMainAppReadyVisible()) {
            return true;
        }

        return !isPermissionPromptVisible();
    }

    public void enterDni(String dni) {
        type(dniField, dni);
    }

    public void clickStartSessionButton() {
        if (isCredentialsFormVisible()) {
            return;
        }

        boolean clicked = clickIfVisible(startSessionButton, LOGIN_BUTTON_WAIT_SECONDS);
        if (!clicked) {
            clicked = clickIfVisible(loginButton, LOGIN_BUTTON_WAIT_SECONDS);
        }

        if (!clicked && !isCredentialsFormVisible()) {
            throw new IllegalStateException("No se encontro el boton inicial de Iniciar sesion");
        }
    }

    public void enterCredentials(String dni, String password) {
        typeUsingFallback(appClientesDniInput, dniField, dni, "DNI");
        typeUsingFallback(appClientesPasswordInput, passwordField, password, "password");
    }

    public void clickFinalLoginButton() {
        boolean clicked = clickIfVisible(appClientesFinalSessionButton, LOGIN_BUTTON_WAIT_SECONDS);
        if (!clicked) {
            clicked = clickIfVisible(loginButton, LOGIN_BUTTON_WAIT_SECONDS);
        }
        if (!clicked) {
            throw new IllegalStateException("No se encontro el boton final de Iniciar sesion");
        }
    }

    public String getEnteredDni() {
        WebElement element = waitForVisible(dniField);
        String value = element.getAttribute("text");
        if (value == null || value.isBlank()) {
            value = element.getText();
        }
        return value == null ? "" : value.trim();
    }

    public void continueAfterDni() {
        click(continueButton);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void tapLoginButton() {
        click(loginButton);
    }

    public boolean isHomeVisible() {
        return isVisible(homeIdentifier);
    }

    public boolean closeInitialAlertWithX(long waitSeconds) {
        return clickIfVisible(appAlertCloseXButton, waitSeconds);
    }

    public boolean isStartupUnexpectedErrorVisible() {
        return isVisible(startupUnexpectedErrorText, STARTUP_ERROR_WAIT_SECONDS);
    }

    public String getStartupUnexpectedErrorText() {
        return getText(startupUnexpectedErrorText);
    }

    private boolean isMainAppReadyVisible() {
        return isVisible(homeIdentifier, APP_READY_WAIT_SECONDS)
                || isVisible(appReadyLosAndesLabel, APP_READY_WAIT_SECONDS);
    }

    private void resolveOptionalPermissionsWithinLimit() {
        long deadlineMillis = System.currentTimeMillis() + (MAX_OPTIONAL_PERMISSIONS_FLOW_SECONDS * 1000);

        while (System.currentTimeMillis() < deadlineMillis) {
            if (!isVisible(permissionMessageLabel, PERMISSION_POLL_SECONDS)) {
                break;
            }

            String normalizedMessage = normalize(getText(permissionMessageLabel));
            if (normalizedMessage.contains(normalize(LOCATION_PERMISSION_FRAGMENT))) {
                boolean clickedLocation = clickIfVisible(locationAllowWhileInUseButton, PERMISSION_ACTION_WAIT_SECONDS);
                if (!clickedLocation) {
                    clickIfVisible(optionalPermissionAllowButton, PERMISSION_ACTION_WAIT_SECONDS);
                }
            } else if (normalizedMessage.contains(normalize(NOTIFICATION_PERMISSION_FRAGMENT))) {
                clickIfVisible(notificationAllowButton, PERMISSION_ACTION_WAIT_SECONDS);
            } else {
                boolean clicked = clickIfVisible(optionalPermissionAllowButton, PERMISSION_ACTION_WAIT_SECONDS);
                if (!clicked) {
                    clickIfVisible(notificationAllowButton, PERMISSION_ACTION_WAIT_SECONDS);
                }
            }

            pause(300);
        }
    }

    private boolean isPermissionPromptVisible() {
        return isVisible(permissionMessageLabel, 2);
    }

    private boolean isCredentialsFormVisible() {
        return isVisible(appClientesDniInput, 2)
                || isVisible(dniField, 2)
                || isVisible(appClientesPasswordInput, 2)
                || isVisible(passwordField, 2);
    }

    private void typeUsingFallback(Locator primaryLocator, Locator fallbackLocator, String value, String fieldName) {
        if (clickIfVisible(primaryLocator, 2)) {
            type(primaryLocator, value);
            return;
        }

        if (clickIfVisible(fallbackLocator, 2)) {
            type(fallbackLocator, value);
            return;
        }

        throw new IllegalStateException("No se encontro el campo de " + fieldName + " para completar credenciales");
    }

    private void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("La espera de permisos fue interrumpida", interruptedException);
        }
    }

    private String normalize(String text) {
        if (text == null) {
            return "";
        }
        return Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT);
    }

    private Locator locatorFromPrefix(String keyPrefix) {
        return locator(
                EnvironmentConfig.getOptional(keyPrefix + ".accessibilityId"),
                EnvironmentConfig.getOptional(keyPrefix + ".resourceId"),
                EnvironmentConfig.getOptional(keyPrefix + ".uiSelector"),
                EnvironmentConfig.getOptional(keyPrefix + ".xpath")
        );
    }
}
