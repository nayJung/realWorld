package saltware.realworld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SaltwareApplication {

	public static void main(String[] args) throws InterruptedException {
		SpringApplication.run(SaltwareApplication.class, args);
		Thread.currentThread().join();
	}

}
