package com.kdt.shop

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

// DB 테이블과 연결되는 클래스(엔티티)라는 표시다. 게시글 한 개가 테이블의 한 행이 된다.
@Entity
// 이 클래스는 shop_post 테이블에 저장된다.
@Table(name = "shop_post")
class Post(member: Member, title: String, body: String) {

    // 글 번호(기본키). 저장할 때 DB가 자동으로 붙여 준다.
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
        internal set

    // member_id에 작성자 id를 저장한다. 일반 조회에서는 작성자 정보가 필요할 때 읽는다.
    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "member_id", nullable = false)
    var member: Member = member
        protected set

    // 글 제목. 비워 둘 수 없고 최대 20자다.
    @field:Column(nullable = false, length = 20)
    var title: String = title
        protected set

    // 글 내용. 비워 둘 수 없고 최대 100자다.
    @field:Column(nullable = false, length = 100)
    var body: String = body
        protected set
}