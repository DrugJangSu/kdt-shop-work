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

@Entity
@Table(name = "museum_exhibit")
class Exhibit(hall: Hall, name: String, description: String) {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
        internal set

    // hall_id에 전시실 id를 저장한다. 전시실 정보는 필요할 때 읽는다.
    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "hall_id", nullable = false)
    var hall: Hall = hall
        protected set

    @field:Column(nullable = false, length = 40)
    var name: String = name
        protected set

    @field:Column(nullable = false, length = 160)
    var description: String = description
        protected set
}