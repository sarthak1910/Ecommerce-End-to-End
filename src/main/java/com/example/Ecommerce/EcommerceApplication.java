package com.example.Ecommerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import io.github.cdimascio.dotenv.Dotenv;
@SpringBootApplication
@EnableJpaAuditing
public class EcommerceApplication {

	public static void main(String[] args) {
		Dotenv dotenv=Dotenv.load();
		dotenv.entries().forEach(entry-> System.setProperty(entry.getKey(),entry.getValue()));
        
        System.out.println("========== ENV CHECK ==========");
        System.out.println("DB_URL: " + System.getProperty("DB_URL"));
        System.out.println("DB_USERNAME: " + System.getProperty("DB_USERNAME"));
        System.out.println("PORT: " + System.getProperty("PORT"));
        System.out.println("================================");
		SpringApplication.run(EcommerceApplication.class, args);
	}

}
