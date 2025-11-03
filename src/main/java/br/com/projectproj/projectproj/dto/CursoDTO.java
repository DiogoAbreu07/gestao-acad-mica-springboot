// Pacote: br.com.projectproj.dto
package br.com.projectproj.projectproj.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CursoDTO {
    private Long id;
    private String nome;
    private int duracaoSemestres;

    // NOTA: Intencionalmente NÃO colocamos o Set<Disciplina> aqui.
    // DTOs devem ser simples. A lógica de associar disciplinas
    // será tratada na camada de Serviço (Service).
}