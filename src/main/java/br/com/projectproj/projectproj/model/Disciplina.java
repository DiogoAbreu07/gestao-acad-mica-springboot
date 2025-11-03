// Pacote: br.com.projectproj.model
package br.com.projectproj.projectproj.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "disciplina")
public class Disciplina {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int cargaHoraria;

    /**
     * @ManyToMany(mappedBy = "disciplinas"):
     * Informa ao JPA que esta relação já foi mapeada
     * pelo campo 'disciplinas' na classe 'Curso'.
     */
    @ManyToMany(mappedBy = "disciplinas")
    private Set<Curso> cursos = new HashSet<>();
}