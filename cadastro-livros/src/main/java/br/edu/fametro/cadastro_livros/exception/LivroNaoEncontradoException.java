package br.edu.fametro.cadastro_livros.exception;

// Lançada quando o id pedido não existe no banco. O TratadorDeErros transforma em 404 Not Found.
public class LivroNaoEncontradoException extends RuntimeException {

    public LivroNaoEncontradoException(Long id) {
        super("Livro com id " + id + " não encontrado");
    }
}
