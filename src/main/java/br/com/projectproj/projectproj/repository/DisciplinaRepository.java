// Pacote: br.com.projectproj.repository
package br.com.projectproj.projectproj.repository;

import br.com.projectproj.projectproj.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
}