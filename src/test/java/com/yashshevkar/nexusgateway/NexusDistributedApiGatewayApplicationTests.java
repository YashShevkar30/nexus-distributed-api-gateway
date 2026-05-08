package com.yashshevkar.nexusgateway;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
class NexusDistributedApiGatewayApplicationTests {

    @Test
    void routesOrdersTrafficThroughGateway() {
        WebTestClient.bindToServer()
            .baseUrl("http://localhost:18080")
            .build()
            .get()
            .uri("/gateway/orders/health?tier=premium")
            .accept(MediaType.APPLICATION_JSON)
            .exchange()
            .expectStatus().isOk()
            .expectBody()
            .jsonPath("$.service").isEqualTo("orders-service")
            .jsonPath("$.tier").isEqualTo("premium");
    }

    @Test
    void returnsNotFoundForUnknownRoutePrefix() {
        WebTestClient.bindToServer()
            .baseUrl("http://localhost:18080")
            .build()
            .get()
            .uri("/gateway/inventory/health")
            .exchange()
            .expectStatus().isNotFound();
    }

}
