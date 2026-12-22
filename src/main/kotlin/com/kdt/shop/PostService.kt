package com.kdt.shop

import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.cache.annotation.CacheEvict
import org.springframework.cache.annotation.Cacheable

@Service
class PostService(
    private val memberRepository: MemberRepository,
    private val postRepository: PostRepository,
) {
    @Transactional(readOnly = true)
    @Cacheable(cacheNames = ["shopPosts"], key = "#pageable.pageNumber + '-' + #pageable.pageSize")
    fun list(pageable: Pageable): PostPageResponse {
        // 요청의 페이지·크기는 사용하고 정렬은 기존 API 기준으로 지정한다.
        val fixed = PageRequest.of(pageable.pageNumber, pageable.pageSize, Sort.by("title", "id"))
        val page = postRepository.findPageItems(fixed)
        return PostPageResponse(
            content = ArrayList(page.content),
            page = page.number,
            size = page.size,
            totalElements = page.totalElements,
        )
    }

    @Transactional(readOnly = true)
    fun one(id: Long): PostResponse = findPost(id).toResponse()

    @Transactional
    @CacheEvict(cacheNames = ["shopPosts"], allEntries = true)
    fun create(request: PostCreateRequest): PostResponse {
        val author = memberRepository.findByLoginId("shop01")
            ?: throw NoSuchElementException("shop01 member missing")
        return savePost(author, request.title, request.body).toResponse()
    }

    @Transactional
    @CacheEvict(cacheNames = ["shopPosts"], allEntries = true)
    fun delete(id: Long) {
        postRepository.delete(findPost(id))
    }

    private fun findPost(id: Long): Post =
        postRepository.findByIdOrNull(id) ?: throw NotFoundException("post missing")

    private fun savePost(author: Member, title: String, body: String): Post =
        postRepository.save(Post(member = author, title = title, body = body))

    // 조회 트랜잭션 안에서 작성자의 loginId를 응답 값으로 꺼낸다.
    private fun Post.toResponse() = PostResponse(
        id = checkNotNull(id),
        title = title,
        loginId = member.loginId,
    )
}