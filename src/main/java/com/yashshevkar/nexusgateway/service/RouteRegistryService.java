package com.yashshevkar.nexusgateway.service;

import com.yashshevkar.nexusgateway.config.GatewayRoutesProperties;
import com.yashshevkar.nexusgateway.domain.RouteDefinition;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class RouteRegistryService {

    private final List<RouteDefinition> routes;

    public RouteRegistryService(GatewayRoutesProperties properties) {
        this.routes = properties.getRoutes().stream()
            .sorted(Comparator.comparingInt((RouteDefinition route) -> route.pathPrefix().length()).reversed())
            .toList();
    }

    public List<RouteDefinition> allRoutes() {
        return routes;
    }

    public Optional<RouteDefinition> lookup(String requestPath) {
        return routes.stream()
            .filter(route -> requestPath.equals(route.pathPrefix()) || requestPath.startsWith(route.pathPrefix() + "/"))
            .findFirst();
    }

    public String downstreamPath(RouteDefinition route, String requestPath) {
        if (!route.stripPrefix()) {
            return requestPath;
        }
        String stripped = requestPath.substring(route.pathPrefix().length());
        return stripped.isBlank() ? "/" : stripped;
    }
}
