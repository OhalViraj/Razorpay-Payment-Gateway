package com.razorpayapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RazorpayPaymentGatewayDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(RazorpayPaymentGatewayDemoApplication.class, args);
		System.out.println("Run Payment App");
	}

}
