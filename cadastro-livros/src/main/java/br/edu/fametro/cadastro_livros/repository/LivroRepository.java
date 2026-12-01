package br.edu.fametro.cadastro_livros.repository;

import br.edu.fametro.cadastro_livros.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repository = acesso ao banco. O JpaRepository já traz pronto:
// save (inserir/atualizar), findAll (listar), findById (buscar), deleteById (excluir), existsById...
@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
}
