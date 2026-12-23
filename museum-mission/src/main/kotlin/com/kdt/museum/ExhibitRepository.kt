package com.kdt.museum

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import com.kdt.museum.querydsl.ExhibitQueries
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

// 전시 테이블을 읽고 쓰는 저장소다.
interface ExhibitRepository : JpaRepository<Exhibit, Long>, ExhibitQueries {
    // 전시와 전시실을 조인해 목록에 필요한 id, name, hallCode만 ExhibitItem에 담는다.
    @Query(
        value = """
            select new com.kdt.museum.ExhibitItem(e.id, e.name, h.code)
            from Exhibit e join e.hall h
        """,
        // 전체 건수는 현재 페이지와 별개로 같은 조인 조건에서 센다.
        countQuery = """
            select count(e) from Exhibit e join e.hall h
        """,
    )
    fun findPageItems(pageable: Pageable): Page<ExhibitItem>
}