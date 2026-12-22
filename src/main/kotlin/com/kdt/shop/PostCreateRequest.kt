package com.kdt.shop

// 글을 만들 때 클라이언트가 보내는 JSON 데이터를 담는 클래스다.
data class PostCreateRequest(
    // 글 제목
    val title: String,
    // 글 내용
    val body: String,
)