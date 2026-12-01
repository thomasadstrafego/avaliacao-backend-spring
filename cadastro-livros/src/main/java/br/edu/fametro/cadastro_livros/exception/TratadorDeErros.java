package br.edu.fametro.cadastro_livros.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.List;

// Captura os erros de TODOS os controllers e devolve uma resposta JSON padronizada.
@RestControllerAdvice
public class TratadorDeErros {

    // Formato do JSON de erro.
    public record CampoInvalido(String campo, String mensagem) {
    }

    public record RespostaErro(LocalDateTime dataHora, int status, String erro, String mensagem,
                               List<CampoInvalido> campos) {
    }

    // 404: id inexistente (consultar, atualizar ou excluir).
    @ExceptionHandler(LivroNaoEncontradoException.class)
    public ResponseEntity<RespostaErro> naoEncontrado(LivroNaoEncontradoException ex) {
        return resposta(HttpStatus.NOT_FOUND, ex.getMessage(), List.of());
    }

    // 400: alguma anotação de validação do LivroRequest falhou (@NotBlank, @Min...).
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespostaErro> dadosInvalidos(MethodArgumentNotValidException ex) {
        List<CampoInvalido> campos = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> new CampoInvalido(erro.getField(), erro.getDefaultMessage()))
                .toList();
        return resposta(HttpStatus.BAD_REQUEST, "Dados inválidos", campos);
    }

    // 400: JSON mal escrito ou tipo errado (ex.: "quantidadeExemplares": "dez" ou 2.5).
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<RespostaErro> jsonInvalido(HttpMessageNotReadableException ex) {
        return resposta(HttpStatus.BAD_REQUEST,
                "JSON inválido: confira a sintaxe e os tipos (quantidadeExemplares deve ser número inteiro)",
                List.of());
    }

    // 400: id que não é número na URL (ex.: GET /livros/abc).
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<RespostaErro> idInvalido(MethodArgumentTypeMismatchException ex) {
        return resposta(HttpStatus.BAD_REQUEST, "O identificador deve ser um número inteiro", List.of());
    }

    private ResponseEntity<RespostaErro> resposta(HttpStatus status, String mensagem, List<CampoInvalido> campos) {
        RespostaErro corpo = new RespostaErro(LocalDateTime.now(), status.value(), status.getReasonPhrase(),
                mensagem, campos);
        return ResponseEntity.status(status).body(corpo);
    }
}
