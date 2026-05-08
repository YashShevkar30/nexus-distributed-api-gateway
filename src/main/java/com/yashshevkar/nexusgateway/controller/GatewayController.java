package com.yashshevkar.nexusgateway.controller;

import com.yashshevkar.nexusgateway.service.RequestForwardingService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class GatewayController {

    private static final String GATEWAY_PREFIX = "/gateway";
    private final RequestForwardingService requestForwardingService;

    public GatewayController(RequestForwardingService requestForwardingService) {
        this.requestForwardingService = requestForwardingService;
    }

    @RequestMapping("/gateway/**")
    public Mono<ResponseEntity<byte[]>> proxyRequest(ServerHttpRequest request) {
        String pathWithinApplication = request.getPath().pathWithinApplication().value();
        String routedPath = pathWithinApplication.substring(GATEWAY_PREFIX.length());
        if (routedPath.isBlank()) {
            routedPath = "/";
        }
        return requestForwardingService.forward(request, routedPath);
    }
}
