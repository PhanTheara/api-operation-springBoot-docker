package com.theara.OperationalizationApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.theara.OperationalizationApplication")
public class OperationalizationApplication {
	public static void main(String[] args) {
		SpringApplication.run(OperationalizationApplication.class, args);
	}
}