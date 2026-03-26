# language: en
@login
Feature: Apertura de AppClientes y gestion de permisos

  Scenario Outline: Abrir app y completar flujo inicial
    Given que el usuario abre la app AppClientes
    When gestiona los permisos iniciales de ubicacion y notificaciones
    And hace click en boron iniciar session
    And ingresa datos "<dni>" y pasword "<password>"
    Then hace click en inciciar session

    Examples:
      | dni      | password   |
      | 71052981 | Joel124578 |
