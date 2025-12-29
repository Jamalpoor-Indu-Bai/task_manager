package com.intermediate.taskmanagerbackend;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@OpenAPIDefinition(
        info = @Info(
                title = "Task Manager Service REST API documentation",
                description = "Task manager service REST API",
                version = "vi",
                contact = @Contact(
                        name = "Indu Bai",
                        email = "indujamalpur16@gmail.com"
                )
        ),
        externalDocs = @ExternalDocumentation(
                description = "sharepoint URL Task Manager Service API",
                url = "example.com"
        )
)
@SpringBootApplication
public class TaskmanagerbackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskmanagerbackendApplication.class, args);
	}

}
