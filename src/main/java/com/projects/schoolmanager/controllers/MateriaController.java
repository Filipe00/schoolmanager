package com.projects.schoolmanager.controllers;

import com.projects.schoolmanager.entities.AlunoMateriaTurma;
import com.projects.schoolmanager.entities.Materia;
import com.projects.schoolmanager.entities.Professor;
import com.projects.schoolmanager.entities.Turma;
import com.projects.schoolmanager.services.MateriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/schoolManager/materia")
public class MateriaController {

    private final MateriaService materiaService;

    public MateriaController(MateriaService materiaService) {
        this.materiaService = materiaService;
    }

    @PostMapping
    public void adicionarMateria(@RequestBody Materia materia) {

        materiaService.adicionarMateria(materia);

    }

    @GetMapping("/{id}")
    public Materia buscarPorId(@PathVariable UUID id) {

        return materiaService.buscarPorId(id);

    }

    @PutMapping
    public void atualizarMateria(@RequestBody Materia materia) {

        materiaService.atualizarMateria(materia);

    }

    @DeleteMapping("/{id}")
    public void deletarMateria(@PathVariable UUID id) {

        materiaService.deletarMateria(id);

    }

    @PutMapping("/{materiaId}/turmas")
    public void adicionarTurma(@PathVariable UUID materiaId, @RequestBody Turma turma) {

        materiaService.adicionarTurma(materiaId, turma);

    }

    @DeleteMapping("/{materiaId}/turmas")
    public void removerTurma(@PathVariable UUID materiaId, @RequestBody Turma turma) {

        materiaService.removerTurma(materiaId, turma);

    }

    @PutMapping("/{materiaId}/professores")
    public void adicionarProfessor(@PathVariable UUID materiaId, @RequestBody Professor professor) {

        materiaService.adicionarProfessor(materiaId, professor);

    }

    @DeleteMapping("/{materiaId}/professores")
    public void removerProfessor(@PathVariable UUID materiaId, @RequestBody Professor professor) {

        materiaService.removerProfessor(materiaId, professor);

    }

    @PutMapping("/{materiaId}/alunoMateriaTurma")
    public void adicionarAlunoMateriaTurma(@PathVariable UUID materiaId, @RequestBody AlunoMateriaTurma alunoMateriaTurma) {

        materiaService.adicionarAlunoMateriaTurma(materiaId, alunoMateriaTurma);

    }

    @DeleteMapping("/{materiaId}/alunoMateriaTurma")
    public void removerAlunoMateriaTurma(@PathVariable UUID materiaId, @RequestBody AlunoMateriaTurma alunoMateriaTurma) {

        materiaService.removerAlunoMateriaTurma(materiaId, alunoMateriaTurma);

    }

    @GetMapping("/analiseDeAprovacaoPorMateria/{id}")
    public List<String> analiseDeAprovacaoPorMateria(@PathVariable UUID id) {

        return materiaService.analiseDeAprovacaoPorMateria(id);

    }

}
