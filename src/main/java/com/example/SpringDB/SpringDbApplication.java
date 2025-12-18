package com.example.SpringDB;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringDbApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDbApplication.class, args);
	}


	@Bean
	CommandLineRunner commandLineRunner(RepEmploye rep){
		return args -> {
			rep.save(new employe(null, "toto", 12000));
			rep.save(new employe(null, "titi", 10000));
			rep.save(new employe(null, "tata", 15000));
			rep.save(new employe(null, "koko", 12500));

		};
	}
}
