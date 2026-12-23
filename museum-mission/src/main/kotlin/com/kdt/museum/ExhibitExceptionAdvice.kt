package com.kdt.museum

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

// 컨트롤러에서 난 예외를 잡아 JSON 응답으로 바꾸는 클래스다.
@RestControllerAdvice
class ExhibitExceptionAdvice {
    // 서비스에서 전시를 찾지 못한 경우(NotFoundException)에만 약속한 404 JSON으로 바꾼다.
    @ExceptionHandler(NotFoundException::class)
    fun handleNotFound(): ResponseEntity<ApiError> =
        ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ApiError("NOT_FOUND", "전시를 찾을 수 없습니다."))
}