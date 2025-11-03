// Pacote: br.com.projectproj.service
package br.com.projectproj.projectproj.service;

import br.com.projectproj.projectproj.dto.ProfessorDTO;
import br.com.projectproj.projectproj.mapper.ProfessorMapper;
import br.com.projectproj.projectproj.model.Professor;
import br.com.projectproj.projectproj.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final ProfessorMapper professorMapper;

    public ProfessorService(ProfessorRepository professorRepository, ProfessorMapper professorMapper) {
        this.professorRepository = professorRepository;
        this.professorMapper = professorMapper;
    }

    /**
     * Salva um novo professor ou atualiza um existente.
     */
    public ProfessorDTO salvarProfessor(ProfessorDTO professorDTO) {
        // 1. DTO -> Model
        Professor professor = professorMapper.toModel(professorDTO);

        // 2. Salva no banco
        Professor professorSalvo = professorRepository.save(professor);

        // 3. Model -> DTO (para retorno)
        return professorMapper.toDTO(professorSalvo);
    }
}