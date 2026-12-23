package com.kdt.museum

// 클라이언트는 이름과 설명만 보낸다. ID와 전시실은 서버가 정한다.
data class ExhibitCreateRequest(
    val name: String,
    val description: String,
)

// 등록과 단건 조회 응답
data class ExhibitResponse(
    val id: Long,
    val name: String,
    val description: String,
    val hallCode: String,
)

// 목록 한 줄. 설명은 담지 않는다.
data class ExhibitItem(
    val id: Long,
    val name: String,
    val hallCode: String,
)

// 페이지 단위 목록 응답: 전시 목록, 페이지 번호, 크기, 전체 개수.
data class ExhibitPageResponse(
    val content: List<ExhibitItem>,
    val page: Int,
    val size: Int,
    val totalElements: Long,
)

// 03차시에서 없는 전시를 요청했을 때 쓰는 오류 응답
data class ApiError(val code: String, val message: String)