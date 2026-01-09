package dev.young.le_grinder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class LeGrinderApplication {

	public static void main(String[] args) {
		SpringApplication.run(LeGrinderApplication.class, args);
	}

}