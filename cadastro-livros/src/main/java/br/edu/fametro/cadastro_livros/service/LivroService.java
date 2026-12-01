package br.edu.fametro.cadastro_livros.service;

import br.edu.fametro.cadastro_livros.exception.LivroNaoEncontradoException;
import br.edu.fametro.cadastro_livros.model.Livro;
import br.edu.fametro.cadastro_livros.recorde.LivroRequest;
import br.edu.fametro.cadastro_livros.recorde.LivroResponse;
import br.edu.fametro.cadastro_livros.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// Service = regras/operações da aplicação. Fica entre o controller e o repository.
@Service
@RequiredArgsConstructor // Lombok cria o construtor que recebe o repository (injeção de dependência).
public class LivroService {

    private final LivroRepository repository;

    public LivroResponse cadastrar(LivroRequest dados) {
        Livro livro = new Livro();
        copiarDados(dados, livro);
        Livro salvo = repository.save(livro); // INSERT
        return LivroResponse.de(salvo);
    }

    public List<LivroResponse> listar() {
        return repository.findAll().stream() // SELECT * FROM livros
                .map(LivroResponse::de)
                .toList();
    }

    public LivroResponse buscarPorId(Long id) {
        return LivroResponse.de(buscarOuFalhar(id));
    }

    public LivroResponse atualizar(Long id, LivroRequest dados) {
        Livro livro = buscarOuFalhar(id);
        copiarDados(dados, livro);
        Livro salvo = repository.save(livro); // UPDATE (porque o livro já tem id)
        return LivroResponse.de(salvo);
    }

    public void excluir(Long id) {
        Livro livro = buscarOuFalhar(id);
        repository.delete(livro); // DELETE
    }

    // Busca no banco; se não existir, lança a exceção que vira 404.
    private Livro buscarOuFalhar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new LivroNaoEncontradoException(id));
    }

    private void copiarDados(LivroRequest dados, Livro livro) {
        livro.setTitulo(dados.titulo().trim());
        livro.setAutor(dados.autor().trim());
        livro.setGenero(dados.genero().trim());
        livro.setQuantidadeExemplares(dados.quantidadeExemplares());
    }
}
