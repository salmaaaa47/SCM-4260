package com.salma.service_b;
import com.salma.service_b.model.Resource;
import com.salma.service_b.repository.ResourceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServiceBApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceBApplication.class, args);
	}

	@Bean
CommandLineRunner initDatabase(ResourceRepository repository) {
    return args -> {

        repository.save(new Resource("4260-R1", 4280, 4280));
        repository.save(new Resource("4260-R2", 4285, 4285));
        repository.save(new Resource("4260-R3", 4290, 4290));

    };
}

}
