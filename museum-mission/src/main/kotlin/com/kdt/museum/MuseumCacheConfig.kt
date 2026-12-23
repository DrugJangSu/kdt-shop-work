package com.kdt.museum

import org.springframework.cache.annotation.EnableCaching
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.redis.cache.RedisCacheConfiguration
import org.springframework.data.redis.cache.RedisCacheManager
import org.springframework.data.redis.connection.RedisConnectionFactory
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer
import org.springframework.data.redis.serializer.RedisSerializationContext
import org.springframework.data.redis.serializer.StringRedisSerializer
import tools.jackson.databind.json.JsonMapper
import tools.jackson.module.kotlin.KotlinModule
import java.time.Duration

// Redis 캐시를 설정하는 클래스다.
@Configuration
// @Cacheable·@CacheEvict가 실제로 동작하게 켠다.
@EnableCaching
class MuseumCacheConfig {
    // 캐시의 만료 시간과 저장 형식을 정한 관리자를 만든다.
    @Bean
    fun museumCacheManager(connectionFactory: RedisConnectionFactory): RedisCacheManager {
        // Kotlin DTO의 생성자를 사용해 캐시 JSON을 목록 응답으로 복원한다.
        val mapper = JsonMapper.builder().addModule(KotlinModule.Builder().build()).build()
        // 이 캐시에는 ExhibitPageResponse 한 종류만 저장하므로, 그 타입으로만 읽고 쓰는 직렬화기를 쓴다.
        val valueSerializer = JacksonJsonRedisSerializer(mapper, ExhibitPageResponse::class.java)
        val config = RedisCacheConfiguration.defaultCacheConfig()
            // 첫 저장 시 만료 시간을 정한다. 캐시를 읽을 때 만료 시간을 다시 늘리지 않는다.
            .entryTtl(Duration.ofMinutes(10))
            // 키는 museumExhibits::0-2처럼 문자열로 저장한다.
            .serializeKeysWith(RedisSerializationContext.SerializationPair.fromSerializer(StringRedisSerializer()))
            .serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(valueSerializer))
        return RedisCacheManager.builder(connectionFactory).cacheDefaults(config).build()
    }
}