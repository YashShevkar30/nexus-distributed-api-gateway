package com.yashshevkar.nexusgateway;

import com.yashshevkar.nexusgateway.config.GatewayRoutesProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(GatewayRoutesProperties.class)
public class NexusDistributedApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(NexusDistributedApiGatewayApplication.class, args);
	}

}
