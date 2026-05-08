package com.yashshevkar.nexusgateway.service;

import com.yashshevkar.nexusgateway.domain.RouteDefinition;
import java.net.URI;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriComponentsBuilder;
import reactor.core.publisher.Mono;

@Service
public class RequestForwardingService {

    private final RouteRegistryService routeRegistryService;
    private final WebClient webClient;

    public RequestForwardingService(RouteRegistryService routeRegistryService, WebClient webClient) {
        this.routeRegistryService = routeRegistryService;
        this.webClient = webClient;
    }

    public Mono<ResponseEntity<byte[]>> forward(ServerHttpRequest incomingRequest, String requestPath) {
        return routeRegistryService.lookup(requestPath)
            .map(route -> executeForward(route, incomingRequest, requestPath))
            .orElseGet(() -> Mono.just(ResponseEntity.notFound().build()));
    }

    private Mono<ResponseEntity<byte[]>> executeForward(RouteDefinition route, ServerHttpRequest incomingRequest, String requestPath) {
        URI targetUri = resolveTargetUri(route, incomingRequest, requestPath);
        return webClient
            .method(incomingRequest.getMethod())
            .uri(targetUri)
            .headers(headers -> copyHeaders(incomingRequest.getHeaders(), headers))
            .body(BodyInserters.fromDataBuffers(incomingRequest.getBody()))
            .exchangeToMono(clientResponse ->
                clientResponse.bodyToMono(byte[].class)
                    .defaultIfEmpty(new byte[0])
                    .map(body -> {
                        HttpHeaders responseHeaders = new HttpHeaders();
                        responseHeaders.addAll(clientResponse.headers().asHttpHeaders());
                        responseHeaders.remove(HttpHeaders.TRANSFER_ENCODING);
                        return ResponseEntity
                            .status(clientResponse.statusCode())
                            .headers(responseHeaders)
                            .body(body);
                    })
            );
    }

    private URI resolveTargetUri(RouteDefinition route, ServerHttpRequest incomingRequest, String requestPath) {
        String downstreamPath = routeRegistryService.downstreamPath(route, requestPath);
        return UriComponentsBuilder
            .fromUriString(route.targetBaseUrl())
            .path(downstreamPath)
            .query(incomingRequest.getURI().getRawQuery())
            .build(true)
            .toUri();
    }

    private void copyHeaders(HttpHeaders source, HttpHeaders target) {
        target.addAll(source);
        target.remove(HttpHeaders.HOST);
        target.remove(HttpHeaders.CONTENT_LENGTH);
    }
}
