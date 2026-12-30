package io.github.LucasDeveloper07.cache.controller;

import io.github.LucasDeveloper07.cache.service.CacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("cache")
@RequiredArgsConstructor
public class CacheController {

    private final CacheService service;

    @PostMapping
    public void clear(@RequestParam("cache-name") String cacheName) {
        service.evictAllCacheValues(cacheName);
    }
}
