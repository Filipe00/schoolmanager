package com.projects.schoolmanager.controllers;

import com.projects.schoolmanager.entities.Aluno;
import com.projects.schoolmanager.entities.AlunoMateriaTurma;
import com.projects.schoolmanager.services.AlunoService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/schoolManager/aluno")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public void adicionarAluno(@RequestBody Aluno aluno) {

        alunoService.adicionarAluno(aluno);

    }

    @GetMapping("/{id}")
    public Aluno buscarPorId(@PathVariable UUID id) {

        return alunoService.buscarPorId(id);

    }

    @PutMapping
    public void atualizarAluno(@RequestBody Aluno aluno) {

        alunoService.atualizarAluno(aluno);

    }

    @DeleteMapping("/{id}")
    public void deletarAluno(@PathVariable UUID id) {

        alunoService.deletarAluno(id);

    }

    @PutMapping("/{alunoId}/materias")
    public void adicionarAlunoMateriaTurma(@PathVariable UUID alunoId, @RequestBody AlunoMateriaTurma alunoMateriaTurma) {

        alunoService.adicionarAlunoMateriaTurma(alunoId, alunoMateriaTurma);

    }

    @DeleteMapping("/{alunoId}/materias")
    public void removerAlunoMateriaTurma(@PathVariable UUID alunoId, @RequestBody AlunoMateriaTurma alunoMateriaTurma) {

        alunoService.removerAlunoMateriaTurma(alunoId, alunoMateriaTurma);

    }


}
