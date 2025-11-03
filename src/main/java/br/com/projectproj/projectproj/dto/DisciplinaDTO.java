// Pacote: br.com.projectproj.dto
package br.com.projectproj.projectproj.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisciplinaDTO {
    private Long id;
    private String nome;
    private int cargaHoraria;

    // Tal como no CursoDTO, não colocamos o Set<Curso> aqui.
}