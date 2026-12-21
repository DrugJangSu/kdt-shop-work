package com.kdt.shop

import com.fasterxml.jackson.annotation.JsonTypeInfo

data class PostResponse(val id: Long, val title: String, val loginId: String)

data class ApiError(val code: String, val message: String)

// 자바 API의 목록 JSON과 이후 Redis 저장값에서 사용하는 타입 이름을 유지한다.
// 식별방법은 클래스(com.kdt.shop.PostItem)
// 타입에 대한 정보를 json에 @class 키에 넣는다.
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.PROPERTY, property = "@class")
data class PostItem(val id: Long, val title: String, val loginId: String)

@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.PROPERTY, property = "@class")
data class PostPageResponse(
    val content: List<PostItem>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
)

// JPQL에서 같은 이름의 별칭을 읽는다.
interface PostListView {
    val id: Long
    val title: String
    val loginId: String
}