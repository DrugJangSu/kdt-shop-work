package com.kdt.museum

import org.springframework.data.jpa.repository.JpaRepository

// 전시실 테이블을 읽고 쓰는 저장소다.
interface HallRepository : JpaRepository<Hall, Long> {
    // 코드가 일치하는 전시실이 없으면 null을 받는다.
    fun findByCode(code: String): Hall?
}