// Pacote: br.com.projectproj.mapper
package br.com.projectproj.projectproj.mapper;

import br.com.projectproj.projectproj.dto.CursoDTO;
import br.com.projectproj.projectproj.model.Curso;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CursoMapper {

    CursoDTO toDTO(Curso curso);

    Curso toModel(CursoDTO cursoDTO);
}