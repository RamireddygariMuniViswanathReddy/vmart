package com.veemart.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

@EnableMongoRepositories
@SpringBootApplication
public class CatalogServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(CatalogServicesApplication.class, args);
	}

}
