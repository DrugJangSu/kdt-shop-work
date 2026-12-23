package com.kdt.museum.querydsl

import com.kdt.museum.Exhibit
import com.kdt.museum.QExhibit.Companion.exhibit
import com.kdt.museum.QHall.Companion.hall
import com.querydsl.jpa.impl.JPAQueryFactory
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.support.PageableExecutionUtils

// 인터페이스 이름 + Impl 규칙에 따라 Spring Data가 이 구현체를 저장소에 연결한다.
class ExhibitQueriesImpl(private val queryFactory: JPAQueryFactory) : ExhibitQueries {
    override fun findWithHall(id: Long): Exhibit? =
        queryFactory.selectFrom(exhibit)
            // 전시를 읽을 때 전시실도 함께 읽는다.
            .join(exhibit.hall, hall).fetchJoin()
            .where(exhibit.id.eq(id))
            // 없으면 null. 없을 때의 HTTP 처리는 서비스에서 정한다.
            .fetchOne()

    override fun findPageWithHall(pageable: Pageable): Page<Exhibit> {
        val content = queryFactory.selectFrom(exhibit)
            .join(exhibit.hall, hall).fetchJoin()
            // 요청의 sort에 관계없이 전시 ID가 큰 것부터 읽는다.
            .orderBy(exhibit.id.desc())
            .offset(pageable.offset)
            .limit(pageable.pageSize.toLong())
            .fetch()
        val countQuery = queryFactory.select(exhibit.count()).from(exhibit)
        // 필요한 경우에만 count 쿼리를 실행해 전체 건수를 얻는다.
        return PageableExecutionUtils.getPage(content, pageable) {
            countQuery.fetchOne() ?: 0L
        }
    }
}