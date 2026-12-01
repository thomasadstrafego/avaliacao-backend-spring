package br.edu.fametro.cadastro_livros;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Classe principal: o "main" que sobe o servidor (Tomcat) com a API.
@SpringBootApplication
@OpenAPIDefinition(info = @Info(
		title = "API Catálogo de Livros",
		version = "1.0",
		description = "Questão 02 - CRUD do catálogo de livros de uma biblioteca"))
public class CadastroLivrosApplication {

	public static void main(String[] args) {
		SpringApplication.run(CadastroLivrosApplication.class, args);
	}

}
