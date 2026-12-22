package com.kdt.shop

import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

// 글 테이블을 읽고 쓰는 저장소다. 기본 기능은 JpaRepository가 제공하고, 아래에 목록 조회를 직접 추가했다.
interface PostRepository : JpaRepository<Post, Long> {
    // SELECT의 id, title, loginId를 이 순서대로 PostItem 생성자에 넘긴다.
    @Query(
        value = """
            select new com.kdt.shop.PostItem(p.id, p.title, m.loginId)
            from Post p join p.member m
        """,
        // 전체 건수는 페이지 크기와 별개다. 필요할 때 같은 조인 조건에서 행 수를 센다.
        countQuery = """
            select count(p) from Post p join p.member m
        """,
    )
    // 글 목록을 PostItem 클래스에 담아 페이지 단위로 조회한다.
    fun findPageItems(pageable: Pageable): Page<PostItem>

    // 인터페이스 방식에서는 select 별칭을 PostListView의 프로퍼티 이름과 맞춘다.
    @Query(
        value = """
            select p.id as id, p.title as title, m.loginId as loginId
            from Post p join p.member m
        """,
        countQuery = """
            select count(p) from Post p join p.member m
        """,
    )
    // 글 목록을 PostListView 인터페이스에 담아 페이지 단위로 조회한다.
    fun findPageView(pageable: Pageable): Page<PostListView>
}