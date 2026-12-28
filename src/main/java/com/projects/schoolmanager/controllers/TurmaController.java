package com.projects.schoolmanager.controllers;

import com.projects.schoolmanager.entities.*;
import com.projects.schoolmanager.services.TurmaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/schoolManager/turma")
public class TurmaController {

    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @PostMapping
    public void adicionarTurma(@RequestBody Turma turma) {

        turmaService.adicionarTurma(turma);

    }

    @GetMapping("/{id}")
    public Turma buscarPorId(@PathVariable UUID id) {

        return turmaService.buscarPorId(id);

    }

    @PutMapping
    public void atualizarTurma(@RequestBody Turma turma) {

        turmaService.atualizarTurma(turma);

    }

    @DeleteMapping("/{id}")
    public void deletarTurma(@PathVariable UUID id) {

        turmaService.deletarTurma(id);

    }

    @PutMapping("/{turmaId}/alunos")
    public void adicionarAluno(@PathVariable UUID turmaId, @RequestBody Aluno aluno) {

        turmaService.adicionarAluno(turmaId, aluno);

    }

    @DeleteMapping("/{turmaId}/alunos")
    public void removerAluno(@PathVariable UUID turmaId, @RequestBody Aluno aluno) {

        turmaService.removerAluno(turmaId, aluno);

    }

    @PutMapping("/{turmaId}/professores")
    public void adicionarProfessor(@PathVariable UUID turmaId, @RequestBody Professor professor) {

        turmaService.adicionarProfessor(turmaId, professor);

    }

    @DeleteMapping("/{turmaId}/professores")
    public void removerProfessor(@PathVariable UUID turmaId, @RequestBody Professor professor) {

        turmaService.removerProfessor(turmaId, professor);

    }

    @PutMapping("/{turmaId}/materias")
    public void adicionarMateria(@PathVariable UUID turmaId, @RequestBody Materia materia) {

        turmaService.adicionarMateria(turmaId, materia);

    }

    @DeleteMapping("/{turmaId}/materias")
    public void removerMateria(@PathVariable UUID turmaId, @RequestBody Materia materia) {

        turmaService.removerMateria(turmaId, materia);

    }

    @PutMapping("/{turmaId}/alunoMateriaTurmas")
    public void adicionarAlunoMateriaTurma(@PathVariable UUID turmaId, @RequestBody AlunoMateriaTurma alunoMateriaTurma) {

        turmaService.adicionarAlunoMateriaTurma(turmaId, alunoMateriaTurma);

    }

    @DeleteMapping("/{turmaId}/alunoMateriaTurmas")
    public void removerAlunoMateriaTurma(@PathVariable UUID turmaId, @RequestBody AlunoMateriaTurma alunoMateriaTurma) {

        turmaService.removerAlunoMateriaTurma(turmaId, alunoMateriaTurma);

    }

    @GetMapping("/{id}/analiseDeAprovacaoPorTurma")
    public List<String> analiseDeAprovacaoPorTurma(@PathVariable UUID id) {

        return turmaService.analiseDeAprovacaoPorTurma(id);

    }

}
