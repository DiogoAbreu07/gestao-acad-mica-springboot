// Pacote: br.com.projectproj.service
package br.com.projectproj.projectproj.service;

import br.com.projectproj.projectproj.dto.AlunoDTO;
import br.com.projectproj.projectproj.mapper.AlunoMapper;
import br.com.projectproj.projectproj.model.Aluno;
import br.com.projectproj.projectproj.repository.AlunoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional // Garante que todos os métodos desta classe sejam transacionais
public class AlunoService {

    // Dependências finais (não podem ser mudadas)
    private final AlunoRepository alunoRepository;
    private final AlunoMapper alunoMapper;

    // Injeção de dependência via construtor
    // O Spring vai automaticamente "injetar" as instâncias aqui
    public AlunoService(AlunoRepository alunoRepository, AlunoMapper alunoMapper) {
        this.alunoRepository = alunoRepository;
        this.alunoMapper = alunoMapper;
    }

    /**
     * Salva um novo aluno ou atualiza um existente.
     * @param alunoDTO Os dados do aluno vindos da camada externa (Controller).
     * @return O AlunoDTO salvo, agora possivelmente com o ID gerado.
     */
    public AlunoDTO salvarAluno(AlunoDTO alunoDTO) {
        // 1. Converte o DTO (dados de fora) para o Modelo (entidade do banco)
        Aluno aluno = alunoMapper.toModel(alunoDTO);

        // 2. Salva o modelo no banco de dados
        // O método save() do JpaRepository serve tanto para criar (INSERT)
        // quanto para atualizar (UPDATE) se o ID já existir no DTO.
        Aluno alunoSalvo = alunoRepository.save(aluno);

        // 3. Converte o modelo salvo de volta para DTO para retornar
        // É uma boa prática retornar a entidade que foi salva.
        return alunoMapper.toDTO(alunoSalvo);
    }

    // Futuramente, podemos adicionar outros métodos aqui, como:
    // public List<AlunoDTO> listarTodosAlunos() { ... }
    // public AlunoDTO buscarAlunoPorId(Long id) { ... }
    // public void deletarAluno(Long id) { ... }
}