package com.testdocker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
@EnableCaching
@SpringBootApplication
public class TestdockerApplication {

	public static void main(String[] args) {
		SpringApplication.run(TestdockerApplication.class, args);
	}

}
