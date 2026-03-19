package com.microservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GreetAPiApplication {

	public static void main(String[] args) {
		SpringApplication.run(GreetAPiApplication.class, args);
	}

}
