package com.example.sim.integration;

import com.example.sim.domain.Order;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

public class ThirdPartyLogisticsService {

    private final WebClient webClient = WebClient.create("http://localhost:8080"); // Mock 3PL server

    public Order sendOrderTo3PL(Order order) {
        return webClient.post()
                .uri("/api/shipments")
                .bodyValue(order)
                .retrieve()
                .bodyToMono(Order.class)
                .block(); // blocking for simplicity
    }
}
