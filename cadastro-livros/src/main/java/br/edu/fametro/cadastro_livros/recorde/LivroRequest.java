package br.edu.fametro.cadastro_livros.recorde;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Dados que o cliente ENVIA no POST e no PUT (o id não vem aqui: é gerado pelo banco).
// As anotações de validação fazem a API responder 400 Bad Request quando algo está errado.
public record LivroRequest(

        @NotBlank(message = "O título é obrigatório")
        @Size(max = 150, message = "O título deve ter no máximo 150 caracteres")
        String titulo,

        @NotBlank(message = "O autor é obrigatório")
        @Size(max = 100, message = "O autor deve ter no máximo 100 caracteres")
        String autor,

        @NotBlank(message = "O gênero é obrigatório")
        @Size(max = 50, message = "O gênero deve ter no máximo 50 caracteres")
        String genero,

        // Validação da questão: número inteiro igual ou superior a zero.
        @NotNull(message = "A quantidade de exemplares é obrigatória")
        @Min(value = 0, message = "A quantidade de exemplares deve ser um número inteiro igual ou superior a zero")
        Integer quantidadeExemplares
) {
}
