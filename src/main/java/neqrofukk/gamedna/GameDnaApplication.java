package neqrofukk.gamedna;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class GameDnaApplication {

	public static void main(String[] args) {
		SpringApplication.run(GameDnaApplication.class, args);
	}

}
