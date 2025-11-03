// Pacote: br.com.projectproj.controller
package br.com.projectproj.projectproj.controller;

import br.com.projectproj.projectproj.dto.DisciplinaDTO;
import br.com.projectproj.projectproj.service.DisciplinaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/disciplinas")
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    public DisciplinaController(DisciplinaService disciplinaService) {
        this.disciplinaService = disciplinaService;
    }

    /**
     * URL: /disciplinas/novo
     */
    @GetMapping("/novo")
    public String formularioDisciplina(Model model) {
        model.addAttribute("disciplina", new DisciplinaDTO());
        return "cadastro-disciplina"; // Nome do ficheiro HTML
    }

    /**
     * URL: /disciplinas/salvar
     */
    @PostMapping("/salvar")
    public String salvarDisciplina(@ModelAttribute("disciplina") DisciplinaDTO disciplinaDTO) {
        disciplinaService.salvarDisciplina(disciplinaDTO);
        return "redirect:/disciplinas/novo";
    }
}