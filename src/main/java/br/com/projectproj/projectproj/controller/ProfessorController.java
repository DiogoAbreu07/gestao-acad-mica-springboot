// Pacote: br.com.projectproj.controller
package br.com.projectproj.projectproj.controller;

import br.com.projectproj.projectproj.dto.ProfessorDTO;
import br.com.projectproj.projectproj.service.ProfessorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    /**
     * URL: /professores/novo
     */
    @GetMapping("/novo")
    public String formularioProfessor(Model model) {
        model.addAttribute("professor", new ProfessorDTO());
        return "cadastro-professor"; // Nome do ficheiro HTML
    }

    /**
     * URL: /professores/salvar
     */
    @PostMapping("/salvar")
    public String salvarProfessor(@ModelAttribute("professor") ProfessorDTO professorDTO) {
        professorService.salvarProfessor(professorDTO);
        return "redirect:/professores/novo";
    }
}