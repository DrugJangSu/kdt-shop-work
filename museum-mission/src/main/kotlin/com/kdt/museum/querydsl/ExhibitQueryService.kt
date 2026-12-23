package com.kdt.museum.querydsl

import com.kdt.museum.Exhibit
import com.kdt.museum.ExhibitRepository
import com.kdt.museum.NotFoundException
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

// 새 조회 서비스는 QueryDSL 저장소의 결과를 HTTP 응답 DTO로 변환한다.
@Service
class ExhibitQueryService(private val exhibitRepository: ExhibitRepository) {
    @Transactional(readOnly = true)
    fun one(id: Long): ExhibitWithHallResponse {
        // 저장소가 null을 반환하면 기존 Advice가 404로 바꿀 예외를 던진다.
        val exhibit = exhibitRepository.findWithHall(id) ?: throw NotFoundException("exhibit missing")
        return exhibit.toWithHallResponse()
    }

    @Transactional(readOnly = true)
    fun page(pageable: Pageable): ExhibitWithHallPageResponse {
        // Page.map으로 각 항목을 DTO로 바꾸고 페이지 번호와 전체 건수는 유지한다.
        val page = exhibitRepository.findPageWithHall(pageable).map { it.toWithHallResponse() }
        return ExhibitWithHallPageResponse(page.content, page.number, page.size, page.totalElements)
    }

    // fetch join으로 함께 읽은 Hall에서 이름과 ID까지 꺼내 응답에 넣는다.
    private fun Exhibit.toWithHallResponse() = ExhibitWithHallResponse(
        id = checkNotNull(id),
        name = name,
        description = description,
        hallId = checkNotNull(hall.id),
        hallCode = hall.code,
        hallName = hall.displayName,
    )
}