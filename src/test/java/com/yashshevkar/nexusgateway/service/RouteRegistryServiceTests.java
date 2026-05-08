package com.yashshevkar.nexusgateway.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.yashshevkar.nexusgateway.config.GatewayRoutesProperties;
import com.yashshevkar.nexusgateway.domain.RouteDefinition;
import java.util.List;
import org.junit.jupiter.api.Test;

class RouteRegistryServiceTests {

    @Test
    void choosesMostSpecificPrefixWhenRoutesOverlap() {
        GatewayRoutesProperties properties = new GatewayRoutesProperties();
        properties.setRoutes(List.of(
            new RouteDefinition("users-root", "/users", "http://localhost:9001", true),
            new RouteDefinition("users-admin", "/users/admin", "http://localhost:9002", true)
        ));
        RouteRegistryService service = new RouteRegistryService(properties);

        RouteDefinition resolved = service.lookup("/users/admin/metrics").orElseThrow();

        assertThat(resolved.id()).isEqualTo("users-admin");
    }

    @Test
    void stripsPrefixWhenEnabled() {
        GatewayRoutesProperties properties = new GatewayRoutesProperties();
        RouteDefinition route = new RouteDefinition("payments", "/payments", "http://localhost:9002", true);
        properties.setRoutes(List.of(route));
        RouteRegistryService service = new RouteRegistryService(properties);

        String downstream = service.downstreamPath(route, "/payments/health");

        assertThat(downstream).isEqualTo("/health");
    }
}
