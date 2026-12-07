package com.zoonza.ningencode;

import com.zoonza.ningencode.testcontainers.TestcontainersConfiguration;
import org.springframework.boot.SpringApplication;

public class TestNingencodeApplication {

	public static void main(String[] args) {
		SpringApplication.from(NingencodeApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
