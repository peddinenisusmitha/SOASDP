package com.klef.ms.sdp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JobServiceApplication {

	public static void main(String[] args) 
	{
		SpringApplication.run(JobServiceApplication.class, args);
		System.out.println("JobService is running...");	
		System.out.print("Microservice Project");
	}

}