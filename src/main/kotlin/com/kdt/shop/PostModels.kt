package com.kdt.shop

import com.fasterxml.jackson.annotation.JsonTypeInfo

// 글 한 건을 응답할 때 쓰는 모델: 글 번호, 제목, 작성자 아이디.
data class PostResponse(val id: Long, val title: String, val loginId: String)

// 에러가 났을 때 응답하는 모델: 에러 코드와 설명 메시지.
data class ApiError(val code: String, val message: String)

// 자바 API의 목록 JSON과 이후 Redis 저장값에서 사용하는 타입 이름을 유지한다.
// 식별방법은 클래스(com.kdt.shop.PostItem)
// 타입에 대한 정보를 json에 @class 키에 넣는다.
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.PROPERTY, property = "@class")
// 목록에 담기는 글 한 줄의 정보다.
data class PostItem(val id: Long, val title: String, val loginId: String)

@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS, include = JsonTypeInfo.As.PROPERTY, property = "@class")
// 페이지 단위 목록 응답: 글 목록, 현재 페이지 번호, 페이지 크기, 전체 글 개수.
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