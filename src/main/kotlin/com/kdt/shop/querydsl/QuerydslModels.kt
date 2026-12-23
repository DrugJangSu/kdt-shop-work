package com.kdt.shop.querydsl

import com.kdt.shop.Post

// 회원 생성 요청: 로그인 아이디와 별명을 받는다.
data class MemberCreateRequest(val loginId: String, val nickname: String)

// 실습 API는 작성자를 memberId로 받는다.
data class QuerydslPostCreateRequest(val memberId: Long, val title: String, val body: String)

// 실습 API의 글 응답: 글 정보와 작성자 정보를 함께 담는다.
data class PostResponseByQueryDSL(
    val id: Long,
    val title: String,
    val body: String,
    val memberId: Long,
    val loginId: String,
    val nickname: String,
)

// fetch join으로 가져온 작성자 값도 응답에 담는다.
fun Post.toQuerydslResponse() = PostResponseByQueryDSL(
    id = checkNotNull(id),
    title = title,
    body = body,
    memberId = checkNotNull(member.id),
    loginId = member.loginId,
    nickname = member.nickname,
)