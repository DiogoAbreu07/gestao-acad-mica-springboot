// Pacote: br.com.projectproj.mapper
package br.com.projectproj.projectproj.mapper;

import br.com.projectproj.projectproj.dto.ProfessorDTO;
import br.com.projectproj.projectproj.model.Professor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfessorMapper {

    ProfessorDTO toDTO(Professor professor);

    Professor toModel(ProfessorDTO professorDTO);
}