plugins {
    java
    id("org.springframework.boot") version "4.1.0"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "ru"
version = "0.0.1-SNAPSHOT"
description = "langchain"
val langchainBetaVer = "1.16.2-beta26"
val langchainVer = langchainBetaVer.substringBefore("-")

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("dev.langchain4j:langchain4j:$langchainVer")
    implementation("dev.langchain4j:langchain4j-ollama:$langchainVer")
    implementation("dev.langchain4j:langchain4j-mcp:$langchainBetaVer")
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")
    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")
    testCompileOnly("org.projectlombok:lombok")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testAnnotationProcessor("org.projectlombok:lombok")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
