package ru.lab6.serviceone.service;

import org.springframework.stereotype.Service;
import ru.lab6.serviceone.client.ServiceTwoClient;
import ru.lab6.serviceone.web.MessageResponse;

@Service
public class AggregationService {
    private final ServiceTwoClient serviceTwoClient;

    public AggregationService(ServiceTwoClient serviceTwoClient) {
        this.serviceTwoClient = serviceTwoClient;
    }

    public MessageResponse getMessages() {
        String serviceTwoMessage;
        try {
            serviceTwoMessage = serviceTwoClient.getMessage();
        } catch (Exception exception) {
            serviceTwoMessage = "Сервис 1 не получил ответ от сервиса 2";
        }
        return new MessageResponse(
                "Ответ от сервиса 1: запрос успешно обработан",
                serviceTwoMessage
        );
    }
}
