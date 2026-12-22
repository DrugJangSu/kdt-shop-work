package com.kdt.shop

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.domain.PageRequest
import org.springframework.data.web.config.EnableSpringDataWebSupport
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer

// 페이지 요청(page, size)의 기본값과 한도를 정하는 설정 클래스다.
@Configuration
// Spring MVC가 page와 size를 읽어 Pageable을 만들 수 있게 한다.
@EnableSpringDataWebSupport
class ShopPageConfig {
    // 페이지 기본값 설정을 Bean으로 등록한다.
    @Bean
    fun pageableCustomizer(): PageableHandlerMethodArgumentResolverCustomizer =
        PageableHandlerMethodArgumentResolverCustomizer { resolver ->
            // 쿼리를 생략했을 때 0번 페이지에서 최대 20건을 읽는 요청을 만든다.
            resolver.setFallbackPageable(PageRequest.of(0, 20))
            // 더 큰 size가 들어와도 페이지 요청의 크기를 최대 100으로 제한한다.
            resolver.setMaxPageSize(100)
        }
}