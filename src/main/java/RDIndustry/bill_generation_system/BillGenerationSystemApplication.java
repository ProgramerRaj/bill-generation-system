package RDIndustry.bill_generation_system;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class BillGenerationSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(BillGenerationSystemApplication.class, args);
	}

}
