package com.apigatewaylibrary;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ApiGatewayLibraryApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayLibraryApplication.class, args);
	}

}
