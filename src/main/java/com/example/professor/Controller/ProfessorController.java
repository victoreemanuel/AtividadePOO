package com.example.professor.Controller;

import com.example.professor.Model.ProfessorModel;
import com.example.professor.Service.ProfessorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/professor")
public class ProfessorController {

    private final ProfessorService professorService;

    @Autowired
    private ProfessorController(ProfessorService professorService){
        this.professorService = professorService;
    }

    @GetMapping
    public List<ProfessorModel> listaProfessores(){
        return professorService.listarProfessores();
    }

    @PostMapping
    public ProfessorModel salvarProfessores(@RequestBody ProfessorModel professorModel){
        return professorService.salvarProfessor(professorModel);
    }

    @PutMapping
    public ProfessorModel atualizarProfessores(@PathVariable Long id, @RequestBody ProfessorModel professorModel){
        return professorService.atualizarProfessor(id, professorModel);
    }

    @DeleteMapping
    public void deletarProfessor(@PathVariable Long id){
        professorService.deletarProfessor(id);
    }

}
