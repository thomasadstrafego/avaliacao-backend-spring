package br.edu.fametro.cadastro_voluntarios.recorde;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Dados que o cliente ENVIA no POST e no PUT (o id não vem aqui: é gerado pelo banco).
// As anotações de validação fazem a API responder 400 Bad Request quando algo está errado.
public record VoluntarioRequest(

        @NotBlank(message = "O nome completo é obrigatório")
        @Size(max = 150, message = "O nome completo deve ter no máximo 150 caracteres")
        String nomeCompleto,

        // Validação da questão: e-mail com formato válido.
        // O regexp exige algo@dominio.extensao (sozinho, o @Email aceitaria "ana@email" sem o ".com").
        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "O e-mail deve ter formato válido",
                regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
        @Size(max = 150, message = "O e-mail deve ter no máximo 150 caracteres")
        String email,

        @NotBlank(message = "O telefone é obrigatório")
        @Size(max = 20, message = "O telefone deve ter no máximo 20 caracteres")
        String telefone,

        @NotBlank(message = "A área de atuação é obrigatória")
        @Size(max = 100, message = "A área de atuação deve ter no máximo 100 caracteres")
        String areaAtuacao
) {
}
