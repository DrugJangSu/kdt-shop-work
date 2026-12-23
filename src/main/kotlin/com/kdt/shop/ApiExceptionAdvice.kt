package com.kdt.shop

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException   // ← 추가
import org.springframework.web.bind.MethodArgumentNotValidException         // ← 추가
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

// 모든 컨트롤러에서 발생한 예외를 한곳에서 잡아 JSON 응답으로 바꿔 주는 클래스다.
@RestControllerAdvice
class ApiExceptionAdvice {
    // 글을 못 찾아 NotFoundException이 나면, 이 메서드가 404 응답을 대신 만든다.
    @ExceptionHandler(NotFoundException::class)
    fun handleNotFound(ex: NotFoundException): ResponseEntity<ApiError> =
        ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiError("NOT_FOUND", "post missing"))

    // JSON 읽기와 DTO 검증에서 생긴 예외를 약속한 400 응답으로 바꾼다.   // ← 추가
    @ExceptionHandler(HttpMessageNotReadableException::class, MethodArgumentNotValidException::class)
    fun handleInvalidBody(ex: Exception): ResponseEntity<ApiError> =
        ResponseEntity.badRequest().body(ApiError("BAD_REQUEST", "invalid body"))
}