// Pacote: br.com.projectproj.model
package br.com.projectproj.projectproj.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "aluno")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cpf;
    private String matricula;

    /**
     * @Embedded: Indica que os campos da classe 'Endereco'
     * devem ser mapeados como colunas na própria tabela 'aluno'.
     */
    @Embedded
    private Endereco endereco;
}