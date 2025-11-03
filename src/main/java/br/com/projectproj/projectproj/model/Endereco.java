// Pacote: br.com.projectproj.model
package br.com.projectproj.projectproj.model;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

/**
 * @Embeddable: Marca esta classe como "incorporável".
 * Ela não terá uma tabela própria, mas será parte de outra entidade.
 */
@Embeddable
@Getter
@Setter
public class Endereco {
    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
}