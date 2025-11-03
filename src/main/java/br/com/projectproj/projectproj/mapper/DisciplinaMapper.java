// Pacote: br.com.projectproj.mapper
package br.com.projectproj.projectproj.mapper;

import br.com.projectproj.projectproj.dto.DisciplinaDTO;
import br.com.projectproj.projectproj.model.Disciplina;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DisciplinaMapper {

    DisciplinaDTO toDTO(Disciplina disciplina);

    Disciplina toModel(DisciplinaDTO disciplinaDTO);
}