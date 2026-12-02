package br.com.artsju_api.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Art`s Ju - Papelaria",
                version = "V1",
                contact = @Contact(
                        name = "Isaias Ribeiro",
                        email = "isaias02dev@gmail.com",
                        url = "artsju.com"
                ))
)
public class OpenApiConfig {
}
