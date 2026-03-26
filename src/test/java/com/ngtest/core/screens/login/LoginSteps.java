package com.ngtest.core.screens.login;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class LoginSteps {

    private final LoginActions loginActions;

    public LoginSteps(LoginActions loginActions) {
        this.loginActions = loginActions;
    }

    @Given("que el usuario abre la app AppClientes")
    public void queElUsuarioAbreLaAppAppClientes() {
        loginActions.openAppAndNavigateToLogin();
    }

    @When("ingresa al flujo de inicio de sesion")
    public void ingresaAlFlujoDeInicioDeSesion() {
        // El flujo de login se inicia desde la pantalla de bienvenida.
    }

    @When("espera la alerta inicial de la app")
    public void esperaLaAlertaInicialDeLaApp() {
        loginActions.waitForInitialAlertWindow();
    }

    @When("gestiona los permisos iniciales de ubicacion y notificaciones")
    public void gestionaLosPermisosInicialesDeUbicacionYNotificaciones() {
        loginActions.resolveInitialPermissions();
    }

    @When("hace click en boron iniciar session")
    public void haceClickEnBoronIniciarSession() {
        loginActions.clickStartSessionButton();
    }

    @When("ingresa datos {string} y pasword {string}")
    public void ingresaDatosYPasword(String dni, String password) {
        loginActions.enterCredentials(dni, password);
    }

    @Then("hace click en inciciar session")
    public void haceClickEnInciciarSession() {
        loginActions.clickFinalLoginButton();
    }

    @Then("cierra la alerta inicial con boton X")
    public void cierraLaAlertaInicialConBotonX() {
        Assertions.assertTrue(
                loginActions.closeInitialAlertWithXIfPresent(),
                "No se encontro una alerta inicial con boton X para cerrar"
        );
    }

    @Then("finaliza el ingreso inicial de la app")
    public void finalizaElIngresoInicialDeLaApp() {
        Assertions.assertTrue(
                loginActions.wasInitialFlowCompleted(),
                "No se pudo completar el flujo inicial de permisos y continuar"
        );
    }

    @When("escribe el DNI {string}")
    public void escribeElDni(String dni) {
        loginActions.enterDni(dni);
    }

    @Then("el campo DNI contiene {string}")
    public void elCampoDniContiene(String dniEsperado) {
        Assertions.assertEquals(dniEsperado, loginActions.getEnteredDni());
    }

    @Then("ingresa la contrasena {string}")
    public void ingresaLaContrasena(String password) {
        loginActions.setPassword(password);
    }

    @Then("luego hace click en boton ingresar")
    public void luegoHaceClickEnBotonIngresar() {
        loginActions.submitCredentials();
    }

    @Then("deberia visualizar la pantalla principal de autenticacion")
    public void deberiaVisualizarLaPantallaPrincipalDeAutenticacion() {
        Assertions.assertTrue(
                loginActions.isUserOnHome(),
                "No se visualizo la pantalla principal de autenticacion"
        );
    }
}
