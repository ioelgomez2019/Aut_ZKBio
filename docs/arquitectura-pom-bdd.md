# Arquitectura Base Escalable POM + BDD

Proyecto: `Aut_AppClientes`

## Objetivo

Esta base del proyecto `Aut_AppClientes` esta preparada para automatizar la app mobile de Caja Los Andes con una arquitectura limpia, mantenible y escalable.

Se usa:

- BDD para expresar escenarios de negocio en Gherkin.
- POM para encapsular pantallas y acciones visuales.
- Business para concentrar la logica del caso de uso.
- Model para encapsular los datos del escenario.
- Mapping para centralizar locators por pantalla.
- Appium para la automatizacion Android.
- Cucumber + JUnit 5 para la ejecucion.

La implementacion actual cubre el flujo base de login en Corebank.

## Estructura del proyecto

```text
src
└── test
    ├── java
    │   └── com
    │       └── automation
    │           ├── business
    │           │   └── CorebankLoginBusiness.java
    │           ├── config
    │           │   └── ConfigManager.java
    │           ├── driver
    │           │   └── DriverManager.java
    │           ├── mappings
    │           │   └── CorebankLoginPageMap.java
    │           ├── models
    │           │   └── LoginData.java
    │           ├── pages
    │           │   ├── BasePage.java
    │           │   └── CorebankLoginPage.java
    │           ├── runners
    │           │   └── CucumberTestSuite.java
    │           └── steps
    │               ├── CorebankLoginStepDefinitions.java
    │               └── Hooks.java
    └── resources
        ├── config
        │   └── environment.config
        ├── features
        │   └── login
        │       └── corebank-login.feature
        └── serenity.conf
```

## Capas

## 1. Feature

Archivo:

- `src/test/resources/features/login/corebank-login.feature`

Aqui vive el caso de negocio en Gherkin.

```gherkin
# language: es
@login
Característica: Inicio de sesion en Corebank
  Como usuario de banca movil
  Quiero ingresar mi DNI en el flujo de login
  Para validar que la pantalla principal de autenticacion carga correctamente

  Esquema del escenario: Ingresar credenciales en pantalla de login
    Dado que el usuario abre la app Corebank
    Cuando ingresa al flujo de inicio de sesion
    Y escribe el DNI "<dni>"
    Entonces el campo DNI contiene "<dni>"
    Y ingresa la contrasena "<contrasena>"
    Y luego hace click en boton ingresar
    Entonces deberia visualizar la pantalla principal de autenticacion

    Ejemplos:
      | dni      | contrasena |
      | 71052981 | Test#8765  |
```

### Donde se ingresan los datos

Los datos del usuario van en `Ejemplos`.

```gherkin
Ejemplos:
  | dni      | contrasena |
  | 71052981 | Test#8765  |
```

Si quieres probar mas usuarios, agregas mas filas.

## 2. Steps

Archivo:

- `src/test/java/com/automation/steps/CorebankLoginStepDefinitions.java`

Responsabilidad:

- traducir los pasos Gherkin a llamadas Java
- mantener los steps delgados
- delegar la logica real a la capa `business`

Los `steps` no deben tener locators ni logica de automatizacion compleja.

## 3. Model

Archivo:

- `src/test/java/com/automation/models/LoginData.java`

Responsabilidad:

- encapsular los datos del login
- transportar `dni` y `password`
- evitar strings sueltos por toda la solucion

## 4. Business

Archivo:

- `src/test/java/com/automation/business/CorebankLoginBusiness.java`

Responsabilidad:

- contener la logica completa del caso de uso
- orquestar las acciones del `page`
- trabajar con el `model`
- dejar los `steps` simples y mantenibles

Regla practica:

Si una secuencia representa una intencion funcional del negocio, debe vivir en `business`.

## 5. Mapping

Archivo:

- `src/test/java/com/automation/mappings/CorebankLoginPageMap.java`

Responsabilidad:

- centralizar los locators de la pantalla de login
- separar el mapeo visual de la logica del page
- hacer mas claro el mantenimiento cuando cambian los XPaths

Actualmente agrupa:

- boton inicial
- permiso opcional
- campo DNI
- boton continuar
- campo contrasena
- boton ingresar
- identificador de home

## 6. Page

Archivos:

- `src/test/java/com/automation/pages/BasePage.java`
- `src/test/java/com/automation/pages/CorebankLoginPage.java`

### BasePage

Centraliza acciones reutilizables:

- esperar visibilidad
- click
- escritura
- lectura de texto
- validacion de visibilidad
- click condicional en elementos opcionales

### CorebankLoginPage

Representa la pantalla y el flujo de login de Corebank.

Responsabilidad:

- abrir el flujo desde la pantalla inicial
- aceptar el permiso opcional
- escribir el DNI
- continuar al siguiente paso
- escribir la contrasena
- pulsar ingresar
- validar la pantalla principal

## 7. Driver

Archivo:

- `src/test/java/com/automation/driver/DriverManager.java`

Responsabilidad:

- inicializar el `AndroidDriver`
- cargar capabilities desde configuracion
- exponer el driver actual
- cerrar la sesion al finalizar

## 8. Hooks

Archivo:

- `src/test/java/com/automation/steps/Hooks.java`

Responsabilidad:

- iniciar el driver antes de cada escenario
- cerrar el driver despues de cada escenario

## 9. Configuracion

Archivos:

- `src/test/java/com/automation/config/ConfigManager.java`
- `src/test/resources/config/environment.config`

### ConfigManager

Lee las propiedades del proyecto y las expone con:

- `get(key)`
- `getOrDefault(key, defaultValue)`

### environment.config

Centraliza:

- capabilities del dispositivo
- package y activity
- URL de Appium
- tiempos de espera
- locators del flujo Corebank

Ejemplo:

```properties
platform.name=Android
automation.name=UiAutomator2
device.name=AndroidDevice
appium.server.url=http://127.0.0.1:4723
locator.welcome.register.button=//android.view.View[@resource-id="welcome_register_button"]/android.widget.Button
```

## 10. Runner

Archivo:

- `src/test/java/com/automation/runners/CucumberTestSuite.java`

Responsabilidad:

- ejecutar Cucumber con JUnit 5
- buscar features en `resources/features`
- usar el paquete `com.automation.steps` como glue

## Flujo completo del login

1. Cucumber lee `corebank-login.feature`.
2. El runner levanta los steps.
3. `Hooks` inicia Appium.
4. El step recibe los datos del escenario.
5. El `Model` encapsula el `dni` y la `contrasena`.
6. El `Business` orquesta el caso de uso.
7. El `Page` ejecuta las acciones sobre la app.
8. El `Mapping` aporta los locators.
9. Se valida que la pantalla principal de autenticacion este visible.
10. `Hooks` cierra el driver.

## Beneficios de esta arquitectura

- Alta mantenibilidad.
- Mayor claridad entre negocio y automatizacion.
- Locators desacoplados de los steps.
- Logica funcional centralizada.
- Datos encapsulados en modelos.
- Facil crecimiento por modulos y flujos.

## Que debes cambiar para ejecutar contra tu app real

En `src/test/resources/config/environment.config` debes actualizar:

- `app.package`
- `app.activity`
- `locator.login.dni.field`
- `locator.login.password.field`
- `locator.login.submit.button`
- `locator.home.identifier`

Si el texto real del campo cambia, ajusta tambien el locator del DNI.

## Como ejecutar

Compilar:

```bash
./gradlew testClasses
```

Ejecutar pruebas:

```bash
./gradlew test
```

## Resumen

La arquitectura final queda separada asi:

- `feature`: define el comportamiento
- `steps`: conecta Gherkin con Java
- `model`: encapsula datos
- `business`: contiene la logica funcional
- `mapping`: concentra locators
- `page`: encapsula pantallas y acciones
- `driver`: maneja Appium
- `config`: centraliza parametros
- `runner`: ejecuta la suite

Con esta base puedes seguir creciendo el proyecto `Aut_AppClientes` de forma ordenada para login, onboarding, transferencias, pagos o cualquier otro flujo de la app.
