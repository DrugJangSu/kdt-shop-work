package com.kdt.museum

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.Table

// 전시 엔티티다. 전시 한 건이 museum_exhibit 테이블의 한 행이 된다.
@Entity
@Table(name = "museum_exhibit")
class Exhibit(hall: Hall, name: String, description: String) {

    // 전시 번호(기본키). 저장할 때 DB가 자동으로 붙인다.
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
        internal set

    // hall_id에 전시실 id를 저장한다. 전시실 정보는 필요할 때 읽는다.
    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "hall_id", nullable = false)
    var hall: Hall = hall
        protected set

    // 전시 이름. 비워 둘 수 없고 최대 40자다.
    @field:Column(nullable = false, length = 40)
    var name: String = name
        protected set

    // 전시 설명. 비워 둘 수 없고 최대 160자다.
    @field:Column(nullable = false, length = 160)
    var description: String = description
        protected set
}