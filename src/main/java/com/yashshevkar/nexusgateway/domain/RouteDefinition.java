package com.yashshevkar.nexusgateway.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RouteDefinition(
    @NotBlank String id,
    @NotBlank @Pattern(regexp = "^/.*", message = "pathPrefix must start with '/'") String pathPrefix,
    @NotBlank String targetBaseUrl,
    boolean stripPrefix
) {
}
