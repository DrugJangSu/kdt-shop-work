package com.kdt.shop

// 외부 JSON과 우리 API의 응답 모델을 구분한다.
// 외부 서버가 보내 주는 글 한 건: 작성자 번호, 글 번호, 제목, 내용.
data class OutSidePost(val userId: Int, val id: Int, val title: String?, val body: String?)


// 외부 글의 제목만 담는 응답이다.
data class OutsideTitle(val title: String)
// 외부 글 한 건의 번호·제목·내용을 담는다.
data class OutSideReference(val id: Int, val title: String, val body: String)
// 외부 글 목록의 한 줄(번호, 제목)이다.
data class OutSideReferenceItem(val id: Int, val title: String)
// 내 글 한 건과 외부 글 한 건을 묶어 응답한다.
data class PostReferenceResponse(val post: PostResponse, val reference: OutSideReference)
// 내 글 한 건과 외부 글 목록을 묶어 응답한다.
data class PostReferencesResponse(val post: PostResponse, val references: List<OutSideReferenceItem>)