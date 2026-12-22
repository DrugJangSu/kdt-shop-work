package com.kdt.museum

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.domain.PageRequest
import org.springframework.data.web.config.EnableSpringDataWebSupport
import org.springframework.data.web.config.PageableHandlerMethodArgumentResolverCustomizer

@Configuration
@EnableSpringDataWebSupport
class MuseumPageConfig {
    @Bean
    fun pageableCustomizer(): PageableHandlerMethodArgumentResolverCustomizer =
        PageableHandlerMethodArgumentResolverCustomizer { resolver ->
            // page와 size를 생략하면 첫 페이지에서 최대 다섯 건을 읽는다.
            resolver.setFallbackPageable(PageRequest.of(0, 5))
            // size를 크게 보내도 최대 20건까지만 읽는다.
            resolver.setMaxPageSize(20)
        }
}