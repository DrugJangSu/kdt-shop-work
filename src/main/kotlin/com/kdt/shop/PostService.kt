package com.kdt.shop

import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Pageable
import org.springframework.data.domain.Sort
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.cache.annotation.CacheEvict
import org.springframework.cache.annotation.Cacheable

// 글 조회·생성·삭제의 실제 업무를 처리하는 서비스다.
@Service
class PostService(
    private val memberRepository: MemberRepository,
    private val postRepository: PostRepository,
) {
    // 글 목록 조회. 결과를 캐시(Redis)에 저장해 같은 요청은 DB 없이 빠르게 응답한다.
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

    // 글 한 건을 조회한다. 읽기만 하므로 readOnly 트랜잭션을 쓴다.
    @Transactional(readOnly = true)
    fun one(id: Long): PostResponse = findPost(id).toResponse()

    // 새 글을 저장한다. 목록이 바뀌므로 저장된 캐시를 모두 지운다.
    @Transactional
    @CacheEvict(cacheNames = ["shopPosts"], allEntries = true)
    fun create(request: PostCreateRequest): PostResponse {
        // 작성자는 아이디가 shop01인 회원으로 고정하며, 없으면 에러를 낸다.
        val author = memberRepository.findByLoginId("shop01")
            ?: throw NoSuchElementException("shop01 member missing")
        val title = requireNotNull(request.title) { "title required" }
        val body = requireNotNull(request.body) { "body required" }
        return savePost(author, title, body).toResponse()
    }

    // 글을 삭제한다. 목록이 바뀌므로 저장된 캐시를 모두 지운다.
    @Transactional
    @CacheEvict(cacheNames = ["shopPosts"], allEntries = true)
    fun delete(id: Long) {
        postRepository.delete(findPost(id))
    }

    // 번호로 글을 찾는다. 없으면 NotFoundException을 던진다.
    private fun findPost(id: Long): Post =
        postRepository.findByIdOrNull(id) ?: throw NotFoundException("post missing")

    // 작성자·제목·내용으로 Post 객체를 만들어 DB에 저장한다.
    private fun savePost(author: Member, title: String, body: String): Post =
        postRepository.save(Post(member = author, title = title, body = body))

    // 조회 트랜잭션 안에서 작성자의 loginId를 응답 값으로 꺼낸다.
    private fun Post.toResponse() = PostResponse(
        id = checkNotNull(id),
        title = title,
        loginId = member.loginId,
    )
    // 회원 번호로 작성자를 찾아 글을 저장하고 새 글 번호를 돌려준다. 목록 캐시는 지운다.
    @Transactional
    @CacheEvict(cacheNames = ["shopPosts"], allEntries = true)
    fun createForMember(memberId: Long, title: String, body: String): Long {
        val author = memberRepository.findByIdOrNull(memberId)
            ?: throw IllegalArgumentException("회원이 없습니다. id=$memberId")
        return checkNotNull(savePost(author, title, body).id)
    }
}