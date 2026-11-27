package ru.lab6.servicetwo.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ServiceTwoController {
    @GetMapping("/message")
    public String message() {
        return "Ответ от сервиса 2: сервис доступен";
    }
}
