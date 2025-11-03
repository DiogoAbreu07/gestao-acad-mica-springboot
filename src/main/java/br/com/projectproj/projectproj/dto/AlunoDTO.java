// Pacote: br.com.projectproj.dto
package br.com.projectproj.projectproj.dto;

import br.com.projectproj.projectproj.model.Endereco;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AlunoDTO {
    private Long id;
    private String nome;
    private String cpf;
    private String matricula;

    // Podemos reutilizar a classe Endereco aqui,
    // pois ela já é uma classe simples sem anotações JPA.
    private Endereco endereco;
}