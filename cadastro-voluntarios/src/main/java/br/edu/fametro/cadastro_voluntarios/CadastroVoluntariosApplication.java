package br.edu.fametro.cadastro_voluntarios;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Classe principal: o "main" que sobe o servidor (Tomcat) com a API.
@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "API Cadastro de Voluntários",
		version = "1.0",
		description = "Questão 18 - CRUD dos voluntários de uma organização comunitária"))
public class CadastroVoluntariosApplication {

	public static void main(String[] args) {
		SpringApplication.run(CadastroVoluntariosApplication.class, args);
	}

}
