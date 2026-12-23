package com.kdt.museum

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

// 없는 전시실을 나타낸다. 없는 전시는 기존 NotFoundException을 그대로 쓴다.   // ← 2절
class HallNotFoundException : RuntimeException()

@RestControllerAdvice
class ExhibitExceptionAdvice {
    // 전시를 찾지 못한 경우 (기존 그대로)
    @ExceptionHandler(NotFoundException::class)
    fun handleNotFound(): ResponseEntity<ApiError> =
        ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ApiError("NOT_FOUND", "전시를 찾을 수 없습니다."))

    // 전시실을 찾지 못한 경우: 같은 404지만 code로 구분한다.                    // ← 2절
    @ExceptionHandler(HallNotFoundException::class)
    fun handleHallNotFound(): ResponseEntity<ApiError> =
        ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ApiError("HALL_NOT_FOUND", "전시실을 찾을 수 없습니다."))
}