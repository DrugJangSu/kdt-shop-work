package com.kdt.museum

import org.springframework.cache.annotation.CacheEvict   // ← 추가
import org.springframework.cache.annotation.Cacheable    // ← 추가
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

// 전시 조회·등록·삭제의 실제 업무를 처리하는 서비스다.
@Service
class ExhibitService(
    private val hallRepository: HallRepository,
    private val exhibitRepository: ExhibitRepository,
) {
    @Transactional(readOnly = true)
    // 같은 페이지 번호와 크기의 목록만 같은 키를 사용한다. 예: page=0, size=2 → museumExhibits::0-2
    @Cacheable(cacheNames = ["museumExhibits"], key = "#pageable.pageNumber + '-' + #pageable.pageSize")  // ← 추가
    fun list(pageable: Pageable): ExhibitPageResponse {
        // 요청의 페이지·크기는 쓰고, 정렬은 전시명 → ID 오름차순으로 고정한다.
        val fixed = PageRequest.of(pageable.pageNumber, pageable.pageSize, Sort.by("name", "id"))
        val page = exhibitRepository.findPageItems(fixed)
        return ExhibitPageResponse(
            content = ArrayList(page.content),
            page = page.number,
            size = page.size,
            totalElements = page.totalElements,
        )
    }

    // 번호로 전시 한 건을 조회한다. 읽기 전용 트랜잭션을 쓴다.
    @Transactional(readOnly = true)
    fun one(id: Long): ExhibitResponse = findExhibit(id).toResponse()

    @Transactional
    // 등록에 성공하면 모든 페이지의 목록 캐시를 지운다.
    @CacheEvict(cacheNames = ["museumExhibits"], allEntries = true)  // ← 추가
    fun create(request: ExhibitCreateRequest): ExhibitResponse {
        // MAIN이 없으면 다른 전시실로 대신하지 않고 등록을 중단한다.
        val hall = hallRepository.findByCode("MAIN")
            ?: throw NoSuchElementException("MAIN hall missing")
        val saved = exhibitRepository.save(
            Exhibit(hall = hall, name = request.name, description = request.description),
        )
        return saved.toResponse()
    }

    @Transactional
    // 삭제에 성공하면 모든 페이지의 목록 캐시를 지운다.
    @CacheEvict(cacheNames = ["museumExhibits"], allEntries = true)  // ← 추가
    fun delete(id: Long) {
        exhibitRepository.delete(findExhibit(id))
    }

    // 번호로 전시를 찾고, 없으면 NotFoundException을 던진다.
    private fun findExhibit(id: Long): Exhibit =
        exhibitRepository.findByIdOrNull(id) ?: throw NotFoundException("exhibit missing")

    // 트랜잭션 안에서 전시실 코드를 꺼내 응답에 담는다.
    private fun Exhibit.toResponse() = ExhibitResponse(
        id = checkNotNull(id),
        name = name,
        description = description,
        hallCode = hall.code,
    )
}