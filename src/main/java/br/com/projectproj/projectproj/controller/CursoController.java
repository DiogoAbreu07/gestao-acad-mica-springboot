// Pacote: br.com.projectproj.controller
package br.com.projectproj.projectproj.controller;

import br.com.projectproj.projectproj.dto.CursoDTO;
import br.com.projectproj.projectproj.service.CursoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    /**
     * URL: /cursos/novo
     */
    @GetMapping("/novo")
    public String formularioCurso(Model model) {
        model.addAttribute("curso", new CursoDTO());
        return "cadastro-curso"; // Nome do ficheiro HTML
    }

    /**
     * URL: /cursos/salvar
     */
    @PostMapping("/salvar")
    public String salvarCurso(@ModelAttribute("curso") CursoDTO cursoDTO) {
        cursoService.salvarCurso(cursoDTO);
        return "redirect:/cursos/novo";
    }
}