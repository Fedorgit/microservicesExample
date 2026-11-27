package ru.lab6.serviceone.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.lab6.serviceone.service.AggregationService;

@RestController
public class MessageController {
    private final AggregationService aggregationService;

    public MessageController(AggregationService aggregationService) {
        this.aggregationService = aggregationService;
    }

    @GetMapping("/message")
    public MessageResponse message() {
        return aggregationService.getMessages();
    }
}
