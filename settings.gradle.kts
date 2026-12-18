plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
rootProject.name = "kdt-shop-kt"
include("museum-mission") // 같은 Wrapper로 빌드할 하위 프로젝트를 등록한다.