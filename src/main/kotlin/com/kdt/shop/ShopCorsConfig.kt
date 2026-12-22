package com.kdt.shop

import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.CorsRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

@Configuration
class ShopCorsConfig : WebMvcConfigurer {
    override fun addCorsMappings(registry: CorsRegistry) {
        // 프런트의 다른 출처 요청을 허용할 대상은 /api/로 시작하는 경로다.
        registry.addMapping("/api/**")
            // 브라우저에서 화면을 여는 주소와 포트까지 일치해야 한다.
            .allowedOrigins("http://127.0.0.1:8000")
            // 사전 요청에서는 브라우저가 실제로 보낼 POST 같은 메서드가 허용되는지 확인한다.
            .allowedMethods("GET", "POST", "DELETE", "OPTIONS")
            .allowedHeaders("Content-Type")
    }
}