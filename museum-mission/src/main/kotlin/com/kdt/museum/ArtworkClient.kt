package com.kdt.museum

import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.http.HttpHeaders
import org.springframework.web.client.body

// 시카고 미술관 서버에 HTTP 요청을 보내 소장품 정보를 가져오는 클래스다.
@Service
class ArtworkClient(
    builder: RestClient.Builder,
    // 외부 서버 주소는 application.yaml의 museum.outside.base-url 값에서 가져온다.
    @Value("\${museum.outside.base-url}") baseUrl: String,
) {
    // Boot가 넣어 준 Builder에 기준 주소를 붙여 클라이언트를 만든다.
    // 기준 주소와 함께, 어떤 앱의 요청인지 밝히는 헤더를 모든 요청에 붙인다.
    private val restClient: RestClient = builder
        .baseUrl(baseUrl)
        // 시카고 미술관 API 문서가 권하는 헤더다.
        .defaultHeader("AIC-User-Agent", "kdt-museum-mission")
        // 자바 기본값 대신 우리 앱 이름을 보낸다.
        .defaultHeader(HttpHeaders.USER_AGENT, "kdt-museum-mission/1.0")
        .build()

    // 소장품 한 건을 읽어 id와 title만 돌려준다. 하나라도 비어 있으면 예외를 던진다.
    fun read(artworkId: Int): ArtworkSummary {
        // artworkId가 129884이면 경로는 /api/v1/artworks/129884?fields=id,title이다.
        val envelope = restClient.get()
            .uri("/api/v1/artworks/{id}?fields=id,title", artworkId)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            // JSON 전체를 바깥 상자(ArtworkEnvelope)로 읽는다. 본문이 없으면 여기서 중단한다.
            .body<ArtworkEnvelope>()
            ?: error("artwork response missing")

        // 안쪽 상자 data가 없으면 중단한다.
        val data = checkNotNull(envelope.data) { "artwork data missing" }

        // id와 title이 둘 다 있을 때만 ?가 없는 ArtworkSummary로 옮겨 담는다.
        return ArtworkSummary(
            id = checkNotNull(data.id) { "artwork id missing" },
            title = checkNotNull(data.title) { "artwork title missing" },
        )
    }
}