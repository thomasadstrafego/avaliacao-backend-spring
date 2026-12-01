package br.edu.fametro.cadastro_livros.recorde;

import br.edu.fametro.cadastro_livros.model.Livro;

// Dados que a API DEVOLVE para o cliente (aqui já vem com o id).
public record LivroResponse(
        Long id,
        String titulo,
        String autor,
        String genero,
        Integer quantidadeExemplares
) {

    // Converte a entidade (banco) para a resposta (JSON).
    public static LivroResponse de(Livro livro) {
        return new LivroResponse(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getGenero(),
                livro.getQuantidadeExemplares()
        );
    }
}
