package com.kdt.shop

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

// 이 클래스가 Spring Boot 앱의 시작점임을 알려 준다.
@SpringBootApplication
class KdtShopApplication

// 프로그램을 실행하면 가장 먼저 호출되는 함수다.
fun main(args: Array<String>) {
    // 설정 클래스와 터미널에서 받은 실행 옵션으로 서버를 시작한다.
    runApplication<KdtShopApplication>(*args)
}