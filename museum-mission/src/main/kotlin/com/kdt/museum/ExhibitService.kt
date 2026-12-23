package com.kdt.museum

import org.springframework.cache.annotation.CacheEvict
import org.springframework.cache.annotation.Cacheable
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ExhibitService(
    private val hallRepository: HallRepository,
    private val exhibitRepository: ExhibitRepository,
) {
    @Transactional(readOnly = true)
    @Cacheable(cacheNames = ["museumExhibits"], key = "#pageable.pageNumber + '-' + #pageable.pageSize")
    fun list(pageable: Pageable): ExhibitPageResponse {
        val fixed = PageRequest.of(pageable.pageNumber, pageable.pageSize, Sort.by("name", "id"))
        val page = exhibitRepository.findPageItems(fixed)
        return ExhibitPageResponse(
            content = ArrayList(page.content),
            page = page.number,
            size = page.size,
            totalElements = page.totalElements,
        )
    }

    @Transactional(readOnly = true)
    fun one(id: Long): ExhibitResponse = findExhibit(id).toResponse()

    @Transactional
    @CacheEvict(cacheNames = ["museumExhibits"], allEntries = true)
    // 기본 등록은 MAIN 코드로 전시실을 고른다.
    fun create(request: ExhibitCreateRequest): ExhibitResponse {
        val hall = hallRepository.findByCode("MAIN")
            ?: throw NoSuchElementException("MAIN hall missing")
        return saveExhibit(hall, request.name, request.description).toResponse()   // ← 2절: 저장을 공통 함수로
    }

    @Transactional
    @CacheEvict(cacheNames = ["museumExhibits"], allEntries = true)
    // 선택 등록은 요청으로 받은 전시실의 숫자 ID로 고른다.                         // ← 2절: 새 메서드
    // 전시실이 없으면 예외가 나서 저장도, 캐시 삭제도 일어나지 않는다.
    fun createForHall(hallId: Long, name: String, description: String): ExhibitResponse {
        val hall = hallRepository.findByIdOrNull(hallId) ?: throw HallNotFoundException()
        return saveExhibit(hall, name, description).toResponse()
    }

    @Transactional
    @CacheEvict(cacheNames = ["museumExhibits"], allEntries = true)
    fun delete(id: Long) {
        exhibitRepository.delete(findExhibit(id))
    }

    // 두 등록에서 전시실을 고르는 기준만 다르고 저장 코드는 같다.                  // ← 2절: 새 함수
    private fun saveExhibit(hall: Hall, name: String, description: String): Exhibit =
        exhibitRepository.save(Exhibit(hall = hall, name = name, description = description))

    private fun findExhibit(id: Long): Exhibit =
        exhibitRepository.findByIdOrNull(id) ?: throw NotFoundException("exhibit missing")

    private fun Exhibit.toResponse() = ExhibitResponse(
        id = checkNotNull(id),
        name = name,
        description = description,
        hallCode = hall.code,
    )
}