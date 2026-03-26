plugins {
    java
    idea
    id("net.serenity-bdd.serenity-gradle-plugin") version "5.3.5"
}

group = "org.qaconf"
version = "1.0-SNAPSHOT"

repositories {
    mavenLocal()
    mavenCentral()
}

val serenityCoreVersion = "5.3.5"
val junitVersion = "5.10.0"
val junitPlatformVersion = "1.10.0"
val cucumberVersion = "7.18.1"
val appiumVersion = "9.2.2"
val allureVersion = "2.29.1"
val mssqlJdbcVersion = "12.8.1.jre11"
val assertjVersion = "3.26.3"
val slf4jVersion = "2.0.17"

dependencies {
    testImplementation(platform("org.junit:junit-bom:$junitVersion"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.junit.platform:junit-platform-suite:$junitPlatformVersion")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher:$junitPlatformVersion")
    testRuntimeOnly("org.slf4j:slf4j-simple:$slf4jVersion")

    testImplementation("io.cucumber:cucumber-java:$cucumberVersion")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:$cucumberVersion")
    testImplementation("io.cucumber:cucumber-picocontainer:$cucumberVersion")
    testImplementation("io.qameta.allure:allure-cucumber7-jvm:$allureVersion")

    implementation("net.serenity-bdd:serenity-core:$serenityCoreVersion")
    implementation("net.serenity-bdd:serenity-screenplay:$serenityCoreVersion")
    implementation("net.serenity-bdd:serenity-screenplay-webdriver:$serenityCoreVersion")
    testImplementation("net.serenity-bdd:serenity-junit5:$serenityCoreVersion")
    testImplementation("net.serenity-bdd:serenity-ensure:$serenityCoreVersion")

    implementation("io.appium:java-client:$appiumVersion")
    testImplementation("com.microsoft.sqlserver:mssql-jdbc:$mssqlJdbcVersion")
    testImplementation("org.assertj:assertj-core:$assertjVersion")
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.named("aggregate"))
}

serenity {
    reports = listOf("single-page-html")
}
