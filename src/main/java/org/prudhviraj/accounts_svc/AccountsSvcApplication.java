package org.prudhviraj.accounts_svc;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.prudhviraj.accounts_svc.dto.AccountsContactInfoDto;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@EnableFeignClients
@EnableConfigurationProperties(AccountsContactInfoDto.class)
@OpenAPIDefinition(
        info = @Info(
                title = "Accounts Service",
                description = "Accounts Service API Documentation",
                version = "v1",
                contact =@Contact(
                        name = "Bavigadda Prudhviraj",
                        email = "prudhviraj729@gmail.com",
                        url = "https://www.linkedin.com/in/bavigadda-prudhviraj-822568210/"

                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "https://www.apache.org/licenses/LICENSE-2.0"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "Github",
                url = "https://github.com/Bavigadda-Prudhviraj"
        )
)
public class AccountsSvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(AccountsSvcApplication.class, args);
    }

}
