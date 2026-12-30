package io.github.LucasDeveloper07.cache.scheduler;

import lombok.extern.log4j.Log4j2;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Component
@Log4j2
public class CacheScheduler {

    @Scheduled(fixedDelay = 60, timeUnit = TimeUnit.SECONDS)
    @CacheEvict("empresas")
    public void clearCache() {
        log.info("Executado: " + LocalDateTime.now());
    }
}
