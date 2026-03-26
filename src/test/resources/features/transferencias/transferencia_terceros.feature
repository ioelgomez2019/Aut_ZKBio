# language: en
@transferencias @ignore
Feature: Transferencia a terceros

  Scenario: Transferir a un tercero del mismo banco
    Given cliente autenticado en AppClientes
    When registra una transferencia a tercero
    Then el sistema confirma la operacion
