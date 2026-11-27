package ru.lab6.serviceone.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "SERVICE-TWO", fallback = ServiceTwoFallback.class)
public interface ServiceTwoClient {
    @GetMapping("/message")
    String getMessage();
}
