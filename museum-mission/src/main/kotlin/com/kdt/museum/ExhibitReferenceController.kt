package com.kdt.museum

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

// 전시 한 건과 외부 소장품 한 건을 함께 돌려주는 조회 전용 API다.
@RestController
@RequestMapping("/api/v1/exhibits")
class ExhibitReferenceController(private val exhibitReferenceService: ExhibitReferenceService) {
    // 예: GET /api/v1/exhibits/3/reference?artworkId=129884
    // 경로의 id는 우리 전시 번호, 쿼리의 artworkId는 시카고 미술관의 소장품 번호다.
    @GetMapping("/{id}/reference")
    fun one(
        @PathVariable("id") id: Long,
        @RequestParam("artworkId") artworkId: Int,
    ): ExhibitReferenceResponse = exhibitReferenceService.one(id, artworkId)
}