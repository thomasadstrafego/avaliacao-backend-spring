package br.edu.fametro.cadastro_voluntarios.repository;

import br.edu.fametro.cadastro_voluntarios.model.Voluntario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Repository = acesso ao banco. O JpaRepository já traz pronto:
// save (inserir/atualizar), findAll (listar), findById (buscar), delete (excluir)...
@Repository
public interface VoluntarioRepository extends JpaRepository<Voluntario, Long> {
}
