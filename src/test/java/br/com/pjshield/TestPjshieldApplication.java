package br.com.pjshield;

import org.springframework.boot.SpringApplication;

public class TestPjshieldApplication {

	public static void main(String[] args) {
		SpringApplication.from(PjshieldApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
