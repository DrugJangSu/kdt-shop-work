package com.kdt.museum

import org.springdoc.core.models.GroupedOpenApi
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

// Swagger 화면에 museum이라는 문서 그룹을 만든다.
@Configuration
class MuseumOpenApiConfig {
    @Bean
    fun museumApi(): GroupedOpenApi =
        // 기본 전시 API뿐 아니라 이후 추가할 /api/v1 경로도 문서에 포함한다.
        GroupedOpenApi.builder().group("museum").pathsToMatch("/api/v1/**").build()
}