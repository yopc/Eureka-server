package com.example.Eukra.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EukraServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(EukraServerApplication.class, args);
	}

}
