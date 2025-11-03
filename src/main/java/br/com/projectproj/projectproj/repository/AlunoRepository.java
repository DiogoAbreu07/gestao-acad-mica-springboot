// Pacote: br.com.projectproj.repository
package br.com.projectproj.projectproj.repository;

import br.com.projectproj.projectproj.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    // A magia do Spring Data JPA!
    // Métodos como save(), findById(), findAll(), deleteById()
    // já estão incluídos e prontos a usar.
}