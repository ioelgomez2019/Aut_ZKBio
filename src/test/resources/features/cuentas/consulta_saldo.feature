# language: en
@cuentas @ignore
Feature: Consulta de saldo

  Scenario: Visualizar saldo disponible
    Given cliente autenticado en AppClientes
    When ingresa al modulo de cuentas
    Then visualiza su saldo disponible
