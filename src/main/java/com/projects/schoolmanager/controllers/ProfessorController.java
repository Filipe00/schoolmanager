package com.projects.schoolmanager.controllers;

import com.projects.schoolmanager.entities.Professor;
import com.projects.schoolmanager.entities.Turma;
import com.projects.schoolmanager.services.ProfessorService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/schoolManager/professor")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @PostMapping
    public void adicionarProfessor(@RequestBody Professor professor) {

        professorService.adicionarProfessor(professor);

    }

    @GetMapping("/{id}")
    public Professor buscarPorId(@PathVariable UUID id) {

        return professorService.buscarPorId(id);

    }

    @PutMapping
    public void atualizarProfessor(@RequestBody Professor professor) {

        professorService.atualizarProfessor(professor);

    }

    @DeleteMapping("/{id}")
    public void deletarProfessor(@PathVariable UUID id) {

        professorService.deletarProfessor(id);

    }

    @PutMapping("/{id}/turmas")
    public void adicionarTurma(@PathVariable UUID id, @RequestBody Turma turma) {

        professorService.adicionarTurma(id, turma);

    }

    @DeleteMapping("/{id}/turmas")
    public void removerTurma(@PathVariable UUID id, @RequestBody Turma turma) {

        professorService.removerTurma(id, turma);

    }

    @GetMapping("/{id}/descontoVA")
    public double descontoVA(@PathVariable UUID id) {

        return professorService.descontoVA(id);

    }

    @GetMapping("/{id}/descontoVT")
    public double descontoVT(@PathVariable UUID id) {

        return professorService.descontoVT(id);

    }

    @GetMapping("/{id}/bonusIndicacao")
    public double bonusIndicacao(@PathVariable UUID id, @RequestParam int quantidadeIndicacoes) {

        return professorService.bonusIndicacao(id, quantidadeIndicacoes);

    }

    @GetMapping("/{id}/salarioComDescontos")
    public double salarioComDescontos(@PathVariable UUID id) {

        return professorService.salarioComDescontos(id);

    }

    @GetMapping("/{id}/valorPorHora")
    public double valorPorHora(@PathVariable UUID id) {

        return professorService.valorPorHora(id);

    }

    @GetMapping("/{id}/bonusSubstituto")
    public double bonusSubstituto(@PathVariable UUID id, @RequestParam int diasComoSubstituto) {

        return professorService.bonusSubstituto(id, diasComoSubstituto);

    }


}
