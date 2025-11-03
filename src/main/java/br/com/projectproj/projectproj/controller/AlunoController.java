// Pacote: br.com.projectproj.controller
package br.com.projectproj.projectproj.controller;

import br.com.projectproj.projectproj.dto.AlunoDTO;
import br.com.projectproj.projectproj.service.AlunoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/alunos") // Todos os URLs desta classe começarão com /alunos
public class AlunoController {

    private final AlunoService alunoService;

    // Injeção do Service
    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    /**
     * Método GET para mostrar o formulário de cadastro.
     * URL: /alunos/novo
     */
    @GetMapping("/novo")
    public String formularioAluno(Model model) {
        // 'model' é o objeto que leva dados do Controller para o HTML.
        // Estamos a enviar um 'aluno' DTO vazio para o formulário poder ser preenchido.
        model.addAttribute("aluno", new AlunoDTO());

        // Retorna o nome do ficheiro HTML (sem .html) que está em 'resources/templates/'
        return "cadastro-aluno";
    }

    /**
     * Método POST para salvar os dados do formulário.
     * URL: /alunos/salvar
     */
    @PostMapping("/salvar")
    public String salvarAluno(@ModelAttribute("aluno") AlunoDTO alunoDTO) {
        // @ModelAttribute pega os dados vindos do formulário
        // e o Spring automaticamente cria o AlunoDTO com eles.
        alunoService.salvarAluno(alunoDTO);

        // "redirect:" é uma boa prática após um POST.
        // Ele redireciona o utilizador de volta para o formulário em branco.
        return "redirect:/alunos/novo";
    }
}