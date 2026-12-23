package com.kdt.shop

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

// 외부 글 번호를 받아 제목만 돌려주는 API다. 외부 호출은 클라이언트에 맡긴다.
@RestController
@RequestMapping("/api/v1/outside/posts")
class OutsidePostController(private val outsidePostClient: OutsidePostClient) {
    // GET 요청의 경로에 있는 번호로 외부 글 제목을 조회한다.
    @GetMapping("/{id}")
    fun one(@PathVariable("id") id: Int): OutsideTitle = outsidePostClient.title(id)
}