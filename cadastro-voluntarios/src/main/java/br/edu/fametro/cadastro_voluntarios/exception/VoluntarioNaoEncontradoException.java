package br.edu.fametro.cadastro_voluntarios.exception;

// Lançada quando o id pedido não existe no banco. O TratadorDeErros transforma em 404 Not Found.
public class VoluntarioNaoEncontradoException extends RuntimeException {

    public VoluntarioNaoEncontradoException(Long id) {
        super("Voluntário com id " + id + " não encontrado");
    }
}
