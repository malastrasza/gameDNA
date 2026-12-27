package neqrofukk.gamedna.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI gameDnaOpenApi() {
        return new OpenAPI().info(new Info()
                .title("GameDNA API")
                .version("v1")
                .description("Private game library and recommendations"));
    }
}
