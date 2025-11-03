// Pacote: br.com.projectproj.service
package br.com.projectproj.projectproj.service;

import br.com.projectproj.projectproj.dto.DisciplinaDTO;
import br.com.projectproj.projectproj.mapper.DisciplinaMapper;
import br.com.projectproj.projectproj.model.Disciplina;
import br.com.projectproj.projectproj.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final DisciplinaMapper disciplinaMapper;

    public DisciplinaService(DisciplinaRepository disciplinaRepository, DisciplinaMapper disciplinaMapper) {
        this.disciplinaRepository = disciplinaRepository;
        this.disciplinaMapper = disciplinaMapper;
    }

    /**
     * Salva uma nova disciplina ou atualiza uma existente.
     */
    public DisciplinaDTO salvarDisciplina(DisciplinaDTO disciplinaDTO) {
        Disciplina disciplina = disciplinaMapper.toModel(disciplinaDTO);
        Disciplina disciplinaSalva = disciplinaRepository.save(disciplina);
        return disciplinaMapper.toDTO(disciplinaSalva);
    }
}