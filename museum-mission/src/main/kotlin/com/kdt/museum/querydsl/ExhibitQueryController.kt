package com.kdt.museum.querydsl

import com.kdt.museum.ExhibitResponse
import com.kdt.museum.ExhibitService
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Pageable
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

// 기본 API와 새 QueryDSL API의 경로를 구분한다.
@RestController
@RequestMapping("/api/v1/querydsl/exhibits")
class ExhibitQueryController(
    private val queryService: ExhibitQueryService,
    private val exhibitService: ExhibitService,
) {
    // 전시 ID로 전시·전시실을 함께 조회한다.
    @GetMapping("/{id}")
    fun one(@PathVariable("id") id: Long): ExhibitWithHallResponse = queryService.one(id)

    // /page라는 고정 경로에서 03차시의 Pageable 설정을 재사용한다.
    @GetMapping("/page")
    fun page(@ParameterObject pageable: Pageable): ExhibitWithHallPageResponse = queryService.page(pageable)

    // 등록은 저장 및 캐시 무효화 규칙이 있는 기존 쓰기 서비스에 맡긴다.
    @PostMapping
    fun create(@RequestBody request: ExhibitForHallRequest): ResponseEntity<ExhibitResponse> {
        val saved = exhibitService.createForHall(request.hallId, request.name, request.description)
        return ResponseEntity.status(HttpStatus.CREATED).body(saved)
    }
}