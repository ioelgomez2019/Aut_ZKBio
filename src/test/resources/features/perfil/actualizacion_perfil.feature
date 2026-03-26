# language: en
@perfil @ignore
Feature: Actualizacion de perfil

  Scenario: Actualizar datos de contacto
    Given cliente autenticado en AppClientes
    When actualiza su informacion de perfil
    Then el sistema guarda los cambios
