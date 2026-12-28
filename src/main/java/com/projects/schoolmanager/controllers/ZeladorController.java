package com.projects.schoolmanager.controllers;

import com.projects.schoolmanager.entities.Zelador;
import com.projects.schoolmanager.services.ZeladorService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(value = "/schoolManager/zelador")
public class ZeladorController {

    private final ZeladorService zeladorService;

    public ZeladorController(ZeladorService zeladorService) {
        this.zeladorService = zeladorService;
    }

    @PostMapping
    public void adicionarZelador(@RequestBody Zelador zelador) {

        zeladorService.adicionarZelador(zelador);

    }

    @GetMapping("/{id}")
    public Zelador buscarPorId(@PathVariable UUID id) {

        return zeladorService.buscarPorId(id);

    }

    @PutMapping
    public void atualizarZelador(@RequestBody Zelador zelador) {

        zeladorService.atualizarZelador(zelador);

    }

    @DeleteMapping("/{id}")
    public void deletarZelador(@PathVariable UUID id) {

        zeladorService.deletarZelador(id);

    }

    @GetMapping("/{id}/descontoVA")
    public double descontoVA(@PathVariable UUID id) {

        return zeladorService.descontoVA(id);

    }

    @GetMapping("/{id}/descontoVT")
    public double descontoVT(@PathVariable UUID id) {

        return zeladorService.descontoVT(id);

    }

    @GetMapping("/{id}/bonusIndicacao")
    public double bonusIndicacao(@PathVariable UUID id, @RequestParam int quantidadeIndicacoes) {

        return zeladorService.bonusIndicacao(id, quantidadeIndicacoes);

    }

    @GetMapping("/{id}/salarioComDescontos")
    public double salarioComDescontos(@PathVariable UUID id) {

        return zeladorService.salarioComDescontos(id);

    }

    @GetMapping("/{id}/valorPorHora")
    public double valorPorHora(@PathVariable UUID id) {

        return zeladorService.valorPorHora(id);

    }

    @GetMapping("/{id}/salarioComInsalubridade")
    public double salarioComInsalubridade(@PathVariable UUID id) {

        return zeladorService.salarioComInsalubridade(id);

    }
}
