package br.edu.fametro.cadastro_voluntarios.recorde;

import br.edu.fametro.cadastro_voluntarios.model.Voluntario;

// Dados que a API DEVOLVE para o cliente (aqui já vem com o id).
public record VoluntarioResponse(
        Long id,
        String nomeCompleto,
        String email,
        String telefone,
        String areaAtuacao
) {

    // Converte a entidade (banco) para a resposta (JSON).
    public static VoluntarioResponse de(Voluntario voluntario) {
        return new VoluntarioResponse(
                voluntario.getId(),
                voluntario.getNomeCompleto(),
                voluntario.getEmail(),
                voluntario.getTelefone(),
                voluntario.getAreaAtuacao()
        );
    }
}
