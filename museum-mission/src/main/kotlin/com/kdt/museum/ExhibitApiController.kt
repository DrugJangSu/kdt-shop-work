package com.kdt.museum

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springdoc.core.annotations.ParameterObject
import org.springframework.data.domain.Pageable
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/exhibits")
@Tag(name = "exhibits", description = "박물관 전시 조회·등록·삭제 API")
class ExhibitApiController(private val exhibitService: ExhibitService) {
    @Operation(summary = "전시 목록 조회")
    @GetMapping
    fun list(@ParameterObject pageable: Pageable): ExhibitPageResponse = exhibitService.list(pageable)

    @GetMapping("/{id}")
    fun one(@PathVariable("id") id: Long): ExhibitResponse = exhibitService.one(id)

    @PostMapping
    // 서비스가 저장한 전시의 DTO를 201 응답에 담는다.
    fun create(@RequestBody request: ExhibitCreateRequest): ResponseEntity<ExhibitResponse> =
        ResponseEntity.status(HttpStatus.CREATED).body(exhibitService.create(request))

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(@PathVariable("id") id: Long) {
        // 서비스 호출이 정상적으로 끝나면 본문 없이 204를 반환한다.
        exhibitService.delete(id)
    }
}