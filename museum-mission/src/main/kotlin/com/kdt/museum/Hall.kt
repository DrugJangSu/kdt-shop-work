package com.kdt.museum

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

// 전시실 엔티티다. 전시실 한 곳이 museum_hall 테이블의 한 행이 된다.
@Entity
@Table(name = "museum_hall")
class Hall(code: String, displayName: String) {

    // INSERT 때 발급받으므로 객체를 만들 때에는 id가 없다.
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null
        internal set

    // 전시실 코드. 다른 전시실과 겹칠 수 없고 최대 16자다.
    @field:Column(nullable = false, unique = true, length = 16)
    var code: String = code
        protected set

    // 화면에 보여 줄 전시실 이름. 최대 40자다.
    @field:Column(name = "display_name", nullable = false, length = 40)
    var displayName: String = displayName
        protected set
}