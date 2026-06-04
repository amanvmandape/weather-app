package com.armaan.weatherapp.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Configuration
public class CaffeineCacheConfig {

    @Bean
    CacheManager caffeineCacheManager() {

        CaffeineCache weatherReportsCache = new CaffeineCache("weatherReports",
                Caffeine
                        .newBuilder()
                        .maximumSize(5000)
                        .expireAfterWrite(1, TimeUnit.MINUTES)
                        .build());

        SimpleCacheManager manager = new SimpleCacheManager();
        manager.setCaches(List.of(weatherReportsCache));
        return manager;
    }
}
