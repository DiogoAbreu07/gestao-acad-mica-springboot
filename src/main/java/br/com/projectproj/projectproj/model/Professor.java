// Pacote: br.com.projectproj.model
package br.com.projectproj.projectproj.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "professor")
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String titulacao; // Ex: Mestre, Doutor
    private String email;
}