package com.yashshevkar.nexusgateway.controller;

import com.yashshevkar.nexusgateway.domain.RouteDefinition;
import com.yashshevkar.nexusgateway.service.RouteRegistryService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/routes")
public class AdminRouteController {

    private final RouteRegistryService routeRegistryService;

    public AdminRouteController(RouteRegistryService routeRegistryService) {
        this.routeRegistryService = routeRegistryService;
    }

    @GetMapping
    public List<RouteDefinition> listRoutes() {
        return routeRegistryService.allRoutes();
    }
}
