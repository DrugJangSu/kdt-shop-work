package com.kdt.museum

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

// 박물관 과제 Spring Boot 앱의 설정 시작점이다.
@SpringBootApplication
class MuseumMissionApplication

// 프로그램을 실행하면 가장 먼저 호출되는 함수다.
fun main(args: Array<String>) {
    // 게시글 앱 대신 과제 모듈의 설정 클래스를 읽어 서버를 시작한다.
    runApplication<MuseumMissionApplication>(*args)
}