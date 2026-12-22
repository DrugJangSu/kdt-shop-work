package com.kdt.museum

import org.springframework.stereotype.Service

// 우리 DB의 전시와 시카고 미술관의 소장품을 함께 묶어 돌려주는 서비스다.
// @Transactional을 붙이지 않는다. 외부 응답을 기다리는 동안 DB 트랜잭션을 열어 두지 않기 위해서다.
@Service
class ExhibitReferenceService(
    private val exhibitService: ExhibitService,
    private val artworkClient: ArtworkClient,
) {
    fun one(id: Long, artworkId: Int): ExhibitReferenceResponse {
        // 1) 03 과제의 단건 조회로 우리 전시를 먼저 찾는다.
        //    전시가 없으면 여기서 NotFoundException이 나서 아래 외부 호출까지 가지 않는다.
        val exhibit = exhibitService.one(id)

        // 2) 위 조회의 트랜잭션이 끝난 뒤에 외부 서버를 호출한다.
        val artwork = artworkClient.read(artworkId)

        // 3) 두 결과를 한 응답으로 묶는다.
        return ExhibitReferenceResponse(exhibit, artwork)
    }
}