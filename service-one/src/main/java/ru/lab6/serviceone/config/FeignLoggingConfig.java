package ru.lab6.serviceone.config;

import feign.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignLoggingConfig {
    @Bean
    Logger.Level feignLoggerLevel() {
        return Logger.Level.BASIC;
    }

    @Bean
    Logger oneLineFeignLogger() {
        return new Logger() {
            private final org.slf4j.Logger log = LoggerFactory.getLogger("Feign-OneLine");

            @Override
            protected void log(String configKey, String format, Object... args) {
                log.info("{} - {}", configKey, String.format(format, args));
            }
        };
    }
}
