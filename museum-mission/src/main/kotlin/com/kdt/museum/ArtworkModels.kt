package com.kdt.museum

// ── 외부(시카고 미술관)에서 읽는 DTO ──
// 응답 전체: {"data": {...}}. data가 없을 수도 있으니 ?를 붙인다.
data class ArtworkEnvelope(val data: ArtworkData?)

// data 안쪽: 소장품 번호와 제목. 둘 중 하나가 빠질 수도 있으니 ?를 붙인다.
data class ArtworkData(val id: Int?, val title: String?)

// ── 우리 API가 돌려주는 DTO ──
// 확인을 마친 소장품 정보라서 ?가 없다.
data class ArtworkSummary(val id: Int, val title: String)

// 전시 한 건(03 과제의 ExhibitResponse) + 소장품 한 건
data class ExhibitReferenceResponse(
    val exhibit: ExhibitResponse,
    val artwork: ArtworkSummary,
)