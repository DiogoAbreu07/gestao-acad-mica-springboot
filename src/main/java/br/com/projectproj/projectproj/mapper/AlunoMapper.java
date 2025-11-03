// Pacote: br.com.projectproj.mapper
package br.com.projectproj.projectproj.mapper;

import br.com.projectproj.projectproj.dto.AlunoDTO;
import br.com.projectproj.projectproj.model.Aluno;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AlunoMapper {

    /**
     * Converte a entidade (Model) Aluno para o AlunoDTO.
     */
    AlunoDTO toDTO(Aluno aluno);

    /**
     * Converte o AlunoDTO para a entidade (Model) Aluno.
     */
    Aluno toModel(AlunoDTO alunoDTO);
}