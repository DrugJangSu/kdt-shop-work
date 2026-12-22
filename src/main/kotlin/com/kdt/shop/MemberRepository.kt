package com.kdt.shop

import org.springframework.data.jpa.repository.JpaRepository

// 회원 테이블을 읽고 쓰는 저장소다. 저장·조회·삭제 기본 기능은 JpaRepository가 제공한다.
interface MemberRepository : JpaRepository<Member, Long> {
    // 일치하는 행이 없으면 null로 받는다.
    fun findByLoginId(loginId: String): Member?
}