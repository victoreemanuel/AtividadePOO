package com.example.professor.Service;

import com.example.professor.Model.ProfessorModel;
import com.example.professor.Repository.ProfessorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;

    public List<ProfessorModel> listarProfessores(){
        return professorRepository.findAll();
    }

    public  ProfessorModel salvarProfessor(ProfessorModel professorModel){
        return professorRepository.save(professorModel);
    }

    public ProfessorModel atualizarProfessor(Long id, ProfessorModel professorModel){
        return professorRepository.save(professorModel);
    }

    public void deletarProfessor(Long id){
        professorRepository.deleteById(id);
    }
}
