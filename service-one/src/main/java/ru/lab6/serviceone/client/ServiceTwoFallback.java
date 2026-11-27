package ru.lab6.serviceone.client;

import org.springframework.stereotype.Component;

@Component
public class ServiceTwoFallback implements ServiceTwoClient {
    @Override
    public String getMessage() {
        return "Сервис 1 не получил ответ от сервиса 2";
    }
}
