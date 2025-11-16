package tn.esprit.tpcafeghofranhajjej.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Gestion Cafe")
                        .version("1.0.0")
                        .description("Documentation Swagger de l’application Spring Boot de gestion de cafe.")
                        .contact(new Contact()
                                .name("Ghofran Hajjej")
                                .email("ghofranhajjejn@gmail.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("http://springdoc.org")));
    }
    @Bean
    public GroupedOpenApi adresseApi() {
        return GroupedOpenApi.builder()
                .group("Adresse")
                .pathsToMatch("/adresses/**")
                .build();
    }

    @Bean
    public GroupedOpenApi articleApi() {
        return GroupedOpenApi.builder()
                .group("Article")
                .pathsToMatch("/articles/**")
                .build();
    }

    @Bean
    public GroupedOpenApi carteFideliteApi() {
        return GroupedOpenApi.builder()
                .group("Cartefidelite")
                .pathsToMatch("/cartesFidelite/**")
                .build();
    }

    @Bean
    public GroupedOpenApi clientApi() {
        return GroupedOpenApi.builder()
                .group("Client")
                .pathsToMatch("/clients/**")
                .build();
    }

    @Bean
    public GroupedOpenApi commandeApi() {
        return GroupedOpenApi.builder()
                .group("Commande")
                .pathsToMatch("/commandes/**")
                .build();
    }

    @Bean
    public GroupedOpenApi detailCommandeApi() {
        return GroupedOpenApi.builder()
                .group("DetailCommande")
                .pathsToMatch("/detailsCommande/**")
                .build();
    }

    @Bean
    public GroupedOpenApi promotionApi() {
        return GroupedOpenApi.builder()
                .group("Promotion")
                .pathsToMatch("/promotions/**")
                .build();
    }
}