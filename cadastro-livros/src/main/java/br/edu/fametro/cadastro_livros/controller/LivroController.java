package br.edu.fametro.cadastro_livros.controller;

import br.edu.fametro.cadastro_livros.recorde.LivroRequest;
import br.edu.fametro.cadastro_livros.recorde.LivroResponse;
import br.edu.fametro.cadastro_livros.service.LivroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Controller = recebe as requisições HTTP e define o status da resposta.
@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
@Tag(name = "Livros", description = "CRUD do catálogo de livros da biblioteca")
public class LivroController {

    private final LivroService service;

    @PostMapping
    @Operation(summary = "Cadastrar livro")
    @ApiResponse(responseCode = "201", description = "Livro cadastrado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    public ResponseEntity<LivroResponse> cadastrar(@RequestBody @Valid LivroRequest dados) {
        LivroResponse livro = service.cadastrar(dados);
        return ResponseEntity.status(HttpStatus.CREATED).body(livro); // 201 Created
    }

    @GetMapping
    @Operation(summary = "Listar todos os livros")
    @ApiResponse(responseCode = "200", description = "Lista de livros")
    public ResponseEntity<List<LivroResponse>> listar() {
        return ResponseEntity.ok(service.listar()); // 200 OK
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar livro pelo identificador")
    @ApiResponse(responseCode = "200", description = "Livro encontrado")
    @ApiResponse(responseCode = "404", description = "Livro não encontrado")
    public ResponseEntity<LivroResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id)); // 200 OK
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar livro pelo identificador")
    @ApiResponse(responseCode = "200", description = "Livro atualizado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @ApiResponse(responseCode = "404", description = "Livro não encontrado")
    public ResponseEntity<LivroResponse> atualizar(@PathVariable Long id, @RequestBody @Valid LivroRequest dados) {
        return ResponseEntity.ok(service.atualizar(id, dados)); // 200 OK
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir livro pelo identificador")
    @ApiResponse(responseCode = "204", description = "Livro excluído")
    @ApiResponse(responseCode = "404", description = "Livro não encontrado")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
