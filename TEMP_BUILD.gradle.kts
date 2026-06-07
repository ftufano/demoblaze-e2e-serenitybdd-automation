plugins {
    id("java")
    id("net.serenity-bdd.serenity-gradle-plugin") version "4.0.12"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("net.serenity-bdd:serenity-core:4.0.12")
    testImplementation("net.serenity-bdd:serenity-cucumber:4.0.12")
    testImplementation("net.serenity-bdd:serenity-screenplay:4.0.12")
    testImplementation("net.serenity-bdd:serenity-screenplay-webdriver:4.0.12")
    testImplementation("org.junit.platform:junit-platform-suite:1.10.0")
    testImplementation("io.cucumber:cucumber-junit-platform-engine:7.14.0")
    testImplementation("com.fasterxml.jackson.core:jackson-databind:2.16.1")
    testImplementation("org.assertj:assertj-core:3.24.2")
    testImplementation("org.slf4j:slf4j-simple:2.0.9")
    testImplementation("junit:junit:4.13.2")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testRuntimeOnly("org.junit.vintage:junit-vintage-engine")
}

tasks.test {
    useJUnitPlatform()
    systemProperty("cucumber.plugin", "pretty")
}

tasks.withType<JavaCompile> {
    sourceCompatibility = "11"
    targetCompatibility = "11"
}tasks.test {
    testLogging {
        events("passed", "skipped", "failed")
    }
    afterSuite(KotlinClosure2<TestDescriptor, TestResult, Unit>({ desc, result ->
        if (desc.parent == null) {
            if (result.testCount == 0L) {
                throw GradleException("No tests executed. This can happen if the provided tag does not match any features.")
            }
        }
        Unit
    }))
}
