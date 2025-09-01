package br.com.projetoescola.escola.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import br.com.projetoescola.escola.entity.Aluno;
import br.com.projetoescola.escola.service.AlunoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;



@Controller
@RequestMapping("/alunos")
public class AlunoController {
    
    //Injeção de dependência da sevice de alunos
    @Autowired
    private AlunoService alunoService;

    //Método para salval um aluno
    @GetMapping("/salvar")
    public String salvar(@ModelAttribute Aluno aluno) {
        alunoService.save(aluno);
        return "redirect:/alunos/listar";
    }

    //Método para listar todos os alunos
    @GetMapping("/listar")
        public String listar(Model model){
            List<Aluno> alunos = alunoService.findAll();
            model.addAttribute("alunos", alunos);
            return "aluno/listarAluno";
        }
    

    //Método para abrir o formulário de aluno
    @GetMapping("/criar")
    public String criaForm(Model model){
        model.addAttribute("aluno", new Aluno());
        return "aluno/formularioAluno";
    }
    }
    
    


