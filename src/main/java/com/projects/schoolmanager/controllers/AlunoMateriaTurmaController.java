package com.projects.schoolmanager.controllers;

import com.projects.schoolmanager.entities.AlunoMateriaTurma;
import com.projects.schoolmanager.services.AlunoMateriaTurmaService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/schoolManager/alunoMateriaTurma")
public class AlunoMateriaTurmaController {

    private final AlunoMateriaTurmaService alunoMateriaTurmaService;

    public AlunoMateriaTurmaController(AlunoMateriaTurmaService alunoMateriaTurmaService) {
        this.alunoMateriaTurmaService = alunoMateriaTurmaService;
    }

    @PostMapping
    public void adicionarAlunoMateriaTurma(@RequestBody AlunoMateriaTurma alunoMateriaTurma) {

        alunoMateriaTurmaService.adicionarAlunoMateriaTurma(alunoMateriaTurma);

    }

    @GetMapping("/{id}")
    public AlunoMateriaTurma buscarPorId(@PathVariable UUID id) {

        return alunoMateriaTurmaService.buscarPorId(id);

    }

    @PutMapping
    public void atualizarAlunoMateriaTurma(@RequestBody AlunoMateriaTurma alunoMateriaTurma) {

        alunoMateriaTurmaService.atualizarAlunoMateriaTurma(alunoMateriaTurma);

    }

    @DeleteMapping("/{id}")
    public void deletarAlunoMateriaTurma(@PathVariable UUID id) {

        alunoMateriaTurmaService.deletarAlunoMateriaTurma(id);

    }

    @GetMapping("/analiseDeAprovacaoIndividual/{id}")
    public String analiseDeAprovacaoIndividual(@PathVariable UUID id) {

        return alunoMateriaTurmaService.analiseDeAprovacaoIndividual(id);

    }
}
