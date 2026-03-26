# Arquitectura AppClientes (basada en tu plantilla, adaptada a banca movil)

## 1) Estructura propuesta en el repositorio

```text
ngtest/
|-- build.gradle.kts
|-- gradle.properties
|-- settings.gradle.kts
|-- Jenkinsfile
|-- apps/
|   `-- appclientes-mobile.apk
|
|-- src/test/resources/
|   |-- config/
|   |   `-- environment.config
|   |-- data/
|   |   |-- cuentas/
|   |   |   `-- consulta_saldo.json
|   |   |-- transferencias/
|   |   |   `-- transferencia_terceros.json
|   |   |-- pagos/
|   |   |   `-- pago_servicio.json
|   |   `-- perfil/
|   |       `-- actualizacion_perfil.json
|   `-- features/
|       |-- login/
|       |   `-- inicioLoginAppClientes.feature
|       |-- cuentas/
|       |   `-- consulta_saldo.feature
|       |-- transferencias/
|       |   `-- transferencia_terceros.feature
|       |-- pagos/
|       |   `-- pago_servicio.feature
|       `-- perfil/
|           `-- actualizacion_perfil.feature
|
`-- src/test/java/com/ngtest/
    |-- core/
    |   |-- config/
    |   |   |-- AppiumConfig.java
    |   |   |-- EnvironmentConfig.java
    |   |   `-- DriverManager.java
    |   |-- constants/
    |   |   |-- Timeout.java
    |   |   |-- RolUsuario.java
    |   |   `-- RutaMenu.java
    |   |-- hooks/
    |   |   |-- CucumberHooks.java
    |   |   `-- ScenarioContext.java
    |   |-- utils/
    |   |   |-- WaitUtil.java
    |   |   |-- SwipeUtil.java
    |   |   |-- AlertUtil.java
    |   |   |-- FormatUtil.java
    |   |   `-- DbUtil.java
    |   |-- base/
    |   |   `-- BaseScreen.java
    |   `-- screens/
    |       |-- login/
    |       |-- home/
    |       |-- navegacion/
    |       `-- alertas/
    |           |-- alertaBiometrica/
    |           `-- alertaConfirmacion/
    |-- modules/
    |   |-- cuentas/
    |   |   |-- constants/
    |   |   |-- data/
    |   |   |-- models/
    |   |   `-- screens/consultaSaldo/
    |   |-- transferencias/
    |   |   |-- constants/
    |   |   |-- data/
    |   |   |-- models/
    |   |   `-- screens/transferenciaTerceros/
    |   |-- pagos/
    |   |   |-- constants/
    |   |   |-- data/
    |   |   |-- models/
    |   |   `-- screens/pagoServicio/
    |   `-- perfil/
    |       |-- constants/
    |       |-- data/
    |       |-- models/
    |       `-- screens/actualizacionPerfil/
    `-- runner/
        `-- TestRunner.java
```

## 2) Conexion entre capas

```text
.feature (Gherkin)
  |
  v
*Steps.java            <- Traduce Gherkin a llamadas Java
  |
  v
*Actions.java          <- Orquestacion + reglas + validaciones
  |                        Usa ScenarioContext para estado entre steps
  |                        Usa models/ para datos tipados
  v
*Screen.java           <- Locators e interacciones elementales UI
  |
  v
BaseScreen + Utils     <- Reuso de waits, swipes, alerts, format, db
  |
  v
DriverManager          <- AndroidDriver singleton por hilo
  |
  v
Appium Driver          <- UiAutomator2 -> dispositivo/emulador
```

## 3) Estrategia de localizadores

Prioridad implementada en `BaseScreen`:

1. `accessibilityId`
2. `resource-id`
3. `UiSelector`
4. `xpath` (ultimo recurso)

## 4) Dependencias por capa (solicitadas)

- Appium: `io.appium:java-client:9.x`
- Cucumber:
  - `io.cucumber:cucumber-java:7.x`
  - `io.cucumber:cucumber-junit-platform-engine:7.x`
  - `io.cucumber:cucumber-picocontainer:7.x`
- Allure: `io.qameta.allure:allure-cucumber7-jvm:2.x`
- SQL Server: `com.microsoft.sqlserver:mssql-jdbc:12.x`
- Assertions: `org.assertj:assertj-core:3.x`
- Logging: `org.slf4j:slf4j-simple:2.x`

## 5) Como ejecutar las pruebas

### 5.1 Prerrequisitos

- Appium levantado en `http://127.0.0.1:4723`
- Dispositivo conectado (debe aparecer en `adb devices`)
- Configuracion correcta en `src/test/resources/config/environment.config`

### 5.2 Comandos con Gradle Wrapper (recomendado en Windows)

Compilar sin ejecutar:

```powershell
.\gradlew.bat testClasses
```

Ejecutar toda la suite:

```powershell
.\gradlew.bat clean test
```

Ejecutar solo login por tag:

```powershell
.\gradlew.bat clean test '-Dcucumber.filter.tags=@login and not @ignore'
```

### 5.3 Comandos con Gradle global (opcional)

Si tienes `gradle` instalado globalmente:

```powershell
gradle clean test
```

Solo login por tag:

```powershell
gradle clean test -Dcucumber.filter.tags="@login and not @ignore"
```

### 5.4 Resultado de ejecucion

- XML de pruebas: `build/test-results/test/`
- Reporte de pruebas: `build/reports/tests/test/index.html`
- Reporte Cucumber HTML: `target/cucumber-reports/cucumber.html`

## 6) Estado actual de implementacion

- `login` esta implementado y ejecutable.
- `cuentas`, `transferencias`, `pagos` y `perfil` quedaron como scaffold base (`@ignore`) para crecer casos reales sin romper la suite actual.
