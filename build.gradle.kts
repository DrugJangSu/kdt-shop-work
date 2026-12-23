plugins {
    kotlin("jvm") version "2.4.21"
    kotlin("plugin.spring") version "2.4.21"
    kotlin("plugin.jpa") version "2.4.21"
    id("org.springframework.boot") version "4.1.2"
    id("io.spring.dependency-management") version "1.1.7"
    id("com.google.devtools.ksp") version "2.3.12"
}

group = "com.kdt"
version = "0.0.1-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

springBoot {
    mainClass.set("com.kdt.shop.KdtShopApplicationKt")
}

val querydslVersion = "7.7"

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("tools.jackson.module:jackson-module-kotlin")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    runtimeOnly("com.mysql:mysql-connector-j")
    implementation("io.github.openfeign.querydsl:querydsl-jpa:$querydslVersion")
    ksp("io.github.openfeign.querydsl:querydsl-ksp-codegen:$querydslVersion")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.0")
    implementation("org.springframework.boot:spring-boot-starter-restclient")
    implementation("org.springframework.boot:spring-boot-starter-cache")
    implementation("org.springframework.boot:spring-boot-starter-data-redis")
    implementation("org.springframework.boot:spring-boot-starter-validation")       // ← 오늘 추가 (06차시)

    testImplementation("org.springframework.boot:spring-boot-starter-webmvc-test")   // ← 오늘 추가 (07차시)
    testImplementation("org.springframework.boot:spring-boot-starter-data-jpa-test") // ← 오늘 추가
    testImplementation("org.mockito.kotlin:mockito-kotlin:6.1.0")                    // ← 오늘 추가

    testRuntimeOnly("com.h2database:h2")                                             // ← 오늘 추가
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")                    // ← 오늘 추가
}

tasks.test {
    useJUnitPlatform()
}