package com.eaztbytes.accounts;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditAwareImpl")
@OpenAPIDefinition(
		info=@Info(
				title="Accounts microservice Rest API Documentation",
				description = "Eazy BANK Account microservice documentation",
				version = "v1",
				contact = @Contact(
						name="Ritwik Bhagat",
						email="contactbhagatritwik@gmail.com",
						url="https://vercel.com"
				),
				license = @License(
						name="Apache 2.0",
						url="https://eazybtyes.com"
				)

		),
		externalDocs=@ExternalDocumentation(
				description = "Rest api documentation",
				url = "https://www.eazybtes.com/swagger-ui.html"
		)
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
