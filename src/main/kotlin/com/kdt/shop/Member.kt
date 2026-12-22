package com.kdt.shop

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

// DB 테이블과 연결되는 클래스(엔티티)라는 표시다. 회원 한 명이 테이블의 한 행이 된다.
@Entity
// 이 클래스는 shop_member 테이블에 저장된다.
@Table(name = "shop_member")
class Member(loginId: String, nickname: String) {

    // INSERT 때 발급받으므로 객체를 만들 때에는 id가 없다.
    // 회원 번호(기본키). 행을 구분하는 고유한 번호다.
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
        internal set

    // 로그인에 쓰는 아이디. 최대 20자이며 다른 회원과 겹칠 수 없다.
    @field:Column(name = "login_id", nullable = false, unique = true, length = 20)
    var loginId: String = loginId
        protected set

    // 화면에 보여 줄 별명. 비워 둘 수 없고 최대 20자다.
    @field:Column(nullable = false, length = 20)
    var nickname: String = nickname
        protected set
}