// Pacote: br.com.projectproj.service
package br.com.projectproj.projectproj.service;

import br.com.projectproj.projectproj.dto.CursoDTO;
import br.com.projectproj.projectproj.mapper.CursoMapper;
import br.com.projectproj.projectproj.model.Curso;
import br.com.projectproj.projectproj.repository.CursoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CursoService {

    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;

    public CursoService(CursoRepository cursoRepository, CursoMapper cursoMapper) {
        this.cursoRepository = cursoRepository;
        this.cursoMapper = cursoMapper;
    }

    /**
     * Salva um novo curso ou atualiza um existente.
     */
    public CursoDTO salvarCurso(CursoDTO cursoDTO) {
        Curso curso = cursoMapper.toModel(cursoDTO);
        Curso cursoSalvo = cursoRepository.save(curso);
        return cursoMapper.toDTO(cursoSalvo);
    }
}