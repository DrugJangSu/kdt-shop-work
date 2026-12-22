package com.kdt.shop

import org.springdoc.core.models.GroupedOpenApi
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ShopOpenApiConfig {
    @Bean
    fun shopApi(): GroupedOpenApi =
        // v1 문서에 표시할 경로를 모은다. 실제 API 매핑은 각 컨트롤러에서 정한다.
        GroupedOpenApi.builder().group("v1").pathsToMatch("/api/v1/**").build()
}