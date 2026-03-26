# language: en
@pagos @ignore
Feature: Pago de servicios

  Scenario: Pagar servicio desde AppClientes
    Given cliente autenticado en AppClientes
    When registra un pago de servicio
    Then el sistema confirma el pago
