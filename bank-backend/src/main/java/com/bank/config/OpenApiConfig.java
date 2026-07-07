package com.bank.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Enterprise Banking Platform API",
                version = "1.0.0",
                description = "REST API for managing customers, accounts, and transactions",
                contact = @Contact(name = "Banking Platform Team"),
                license = @License(name = "Private")
        ),
        servers = {
                @Server(url = "/api", description = "Default server")
        }
)
public class OpenApiConfig {}
