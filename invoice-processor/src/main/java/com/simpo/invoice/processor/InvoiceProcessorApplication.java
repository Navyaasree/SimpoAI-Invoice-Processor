package com.simpo.invoice.processor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
@EnableAsync
@SpringBootApplication
public class InvoiceProcessorApplication {

	public static void main(String[] args) {
		SpringApplication.run(InvoiceProcessorApplication.class, args);
	}

}
