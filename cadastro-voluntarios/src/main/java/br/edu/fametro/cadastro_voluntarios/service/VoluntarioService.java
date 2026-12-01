package br.edu.fametro.cadastro_voluntarios.service;

import br.edu.fametro.cadastro_voluntarios.exception.VoluntarioNaoEncontradoException;
import br.edu.fametro.cadastro_voluntarios.model.Voluntario;
import br.edu.fametro.cadastro_voluntarios.recorde.VoluntarioRequest;
import br.edu.fametro.cadastro_voluntarios.recorde.VoluntarioResponse;
import br.edu.fametro.cadastro_voluntarios.repository.VoluntarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// Service = regras/operações da aplicação. Fica entre o controller e o repository.
@Service
@RequiredArgsConstructor // Lombok cria o construtor que recebe o repository (injeção de dependência).
public class VoluntarioService {

    private final VoluntarioRepository repository;

    public VoluntarioResponse cadastrar(VoluntarioRequest dados) {
        Voluntario voluntario = new Voluntario();
        copiarDados(dados, voluntario);
        Voluntario salvo = repository.save(voluntario); // INSERT
        return VoluntarioResponse.de(salvo);
    }

    public List<VoluntarioResponse> listar() {
        return repository.findAll().stream() // SELECT * FROM voluntarios
                .map(VoluntarioResponse::de)
                .toList();
    }

    public VoluntarioResponse buscarPorId(Long id) {
        return VoluntarioResponse.de(buscarOuFalhar(id));
    }

    public VoluntarioResponse atualizar(Long id, VoluntarioRequest dados) {
        Voluntario voluntario = buscarOuFalhar(id);
        copiarDados(dados, voluntario);
        Voluntario salvo = repository.save(voluntario); // UPDATE (porque o voluntário já tem id)
        return VoluntarioResponse.de(salvo);
    }

    public void excluir(Long id) {
        Voluntario voluntario = buscarOuFalhar(id);
        repository.delete(voluntario); // DELETE
    }

    // Busca no banco; se não existir, lança a exceção que vira 404.
    private Voluntario buscarOuFalhar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new VoluntarioNaoEncontradoException(id));
    }

    private void copiarDados(VoluntarioRequest dados, Voluntario voluntario) {
        voluntario.setNomeCompleto(dados.nomeCompleto().trim());
        voluntario.setEmail(dados.email().trim().toLowerCase());
        voluntario.setTelefone(dados.telefone().trim());
        voluntario.setAreaAtuacao(dados.areaAtuacao().trim());
    }
}
