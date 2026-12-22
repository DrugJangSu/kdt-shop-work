package com.kdt.museum

import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.CorsRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

// 07차시 박물관 화면(8001)에서 이 API(8082)를 호출할 수 있게 허용하는 설정이다.
@Configuration
class MuseumCorsConfig : WebMvcConfigurer {
    override fun addCorsMappings(registry: CorsRegistry) {
        // 브라우저가 보내는 출처의 스킴·호스트·포트가 모두 같아야 한다.
        registry.addMapping("/api/**")
            .allowedOrigins("http://127.0.0.1:8001")
            .allowedMethods("GET", "POST", "DELETE", "OPTIONS")
            .allowedHeaders("Content-Type")
    }
}