// Pacote: br.com.projectproj.repository
package br.com.projectproj.projectproj.repository;

import br.com.projectproj.projectproj.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}