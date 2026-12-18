plugins {
    // 플러그인 버전은 최상위 빌드에서 결정한다.
    kotlin("jvm")
    kotlin("plugin.spring")
    id("org.springframework.boot")
    id("io.spring.dependency-management")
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
    // main을 담는 JVM 클래스 이름이다.
    mainClass.set("com.kdt.museum.MuseumMissionApplicationKt")
}

dependencies {
    // 이 모듈의 HTTP 요청 처리와 Kotlin JSON 변환에 사용한다.
    implementation("org.springframework.boot:spring-boot-starter-webmvc")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("tools.jackson.module:jackson-module-kotlin")
}