package br.edu.fametro.cadastro_voluntarios.controller;

import br.edu.fametro.cadastro_voluntarios.recorde.VoluntarioRequest;
import br.edu.fametro.cadastro_voluntarios.recorde.VoluntarioResponse;
import br.edu.fametro.cadastro_voluntarios.service.VoluntarioService;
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
@RequestMapping("/voluntarios")
@RequiredArgsConstructor
@Tag(name = "Voluntários", description = "CRUD dos voluntários da organização comunitária")
public class VoluntarioController {

    private final VoluntarioService service;

    @PostMapping
    @Operation(summary = "Cadastrar voluntário")
    @ApiResponse(responseCode = "201", description = "Voluntário cadastrado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    public ResponseEntity<VoluntarioResponse> cadastrar(@RequestBody @Valid VoluntarioRequest dados) {
        VoluntarioResponse voluntario = service.cadastrar(dados);
        return ResponseEntity.status(HttpStatus.CREATED).body(voluntario); // 201 Created
    }

    @GetMapping
    @Operation(summary = "Listar todos os voluntários")
    @ApiResponse(responseCode = "200", description = "Lista de voluntários")
    public ResponseEntity<List<VoluntarioResponse>> listar() {
        return ResponseEntity.ok(service.listar()); // 200 OK
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar voluntário pelo identificador")
    @ApiResponse(responseCode = "200", description = "Voluntário encontrado")
    @ApiResponse(responseCode = "404", description = "Voluntário não encontrado")
    public ResponseEntity<VoluntarioResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id)); // 200 OK
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar voluntário pelo identificador")
    @ApiResponse(responseCode = "200", description = "Voluntário atualizado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @ApiResponse(responseCode = "404", description = "Voluntário não encontrado")
    public ResponseEntity<VoluntarioResponse> atualizar(@PathVariable Long id,
                                                        @RequestBody @Valid VoluntarioRequest dados) {
        return ResponseEntity.ok(service.atualizar(id, dados)); // 200 OK
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir voluntário pelo identificador")
    @ApiResponse(responseCode = "204", description = "Voluntário excluído")
    @ApiResponse(responseCode = "404", description = "Voluntário não encontrado")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}
