package com.projects.schoolmanager.services;

import com.projects.schoolmanager.entities.Zelador;
import com.projects.schoolmanager.repositories.ZeladorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ZeladorService {

    private final ZeladorRepository zeladorRepository;

    public ZeladorService(ZeladorRepository zeladorRepository) {
        this.zeladorRepository = zeladorRepository;
    }

    @Transactional
    public void adicionarZelador(Zelador zelador) {

        if (zelador == null) {
            throw new IllegalArgumentException(
                    "Este objeto se encontra nulo."
            );
        }

        if (zelador.getNome() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'nome' deste objeto se encontra nulo."
            );
        }

        if (zelador.getDataNascimento() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'dataNascimento' deste objeto se encontra nulo."
            );
        }

        if (zelador.getDataContrato() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'dataContrato' deste objeto se encontra nulo."
            );
        }

        if (zelador.getSalario() <= 0.0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        if (zelador.getHorasTrabalhadas() < 0) {
            throw new IllegalArgumentException(
                    "O atributo 'horasTrabalhadas' deste objeto se encontra menor que 0."
            );
        }

        if (zelador.getBonusInsalubridade() < 0.0) {
            throw new IllegalArgumentException(
                    "O atributo 'bonusInsalubridade' deste objeto se encontra menor que 0."
            );
        }

        zeladorRepository.save(zelador);

    }

    public Zelador buscarPorId(UUID id) {

        return zeladorRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                                "Este objeto não foi encontrado."
                        )
                );

    }

    @Transactional
    public void atualizarZelador(Zelador zelador) {

        if (zelador == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Zelador' se encontra nulo"
            );
        }

        Zelador zeladorExistente = zeladorRepository.findById(zelador.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        zeladorExistente.setNome(zelador.getNome());
        zeladorExistente.setDataNascimento(zelador.getDataNascimento());
        zeladorExistente.setDescricao(zelador.getDescricao());
        zeladorExistente.setDataContrato(zelador.getDataContrato());
        zeladorExistente.setSalario(zelador.getSalario());
        zeladorExistente.setHorasTrabalhadas(zelador.getHorasTrabalhadas());
        zeladorExistente.setPossuiVA(zelador.isPossuiVA());
        zeladorExistente.setValorVA(zelador.getValorVA());
        zeladorExistente.setPossuiVT(zelador.isPossuiVT());
        zeladorExistente.setValorVT(zelador.getValorVT());

        zeladorExistente.setBonusInsalubridade(zelador.getBonusInsalubridade());
        zeladorExistente.setInsalubridade(zelador.isInsalubridade());

    }

    @Transactional
    public void deletarZelador(UUID id) {

        Zelador zelador = zeladorRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        zeladorRepository.delete(zelador);

    }

    public double descontoVA(Zelador zelador) {

        if (zelador == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Zelador' se encontra nulo"
            );
        }

        Zelador zeladorExistente = zeladorRepository.findById(zelador.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (zeladorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        return zeladorExistente.descontoVA();

    }

    public double descontoVT(Zelador zelador) {

        if (zelador == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Zelador' se encontra nulo"
            );
        }

        Zelador zeladorExistente = zeladorRepository.findById(zelador.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (zeladorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        return zeladorExistente.descontoVT();

    }

    public double bonusIndicacao(Zelador zelador, int quantidadeIndicacoes) {

        if (zelador == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Zelador' se encontra nulo"
            );
        }

        Zelador zeladorExistente = zeladorRepository.findById(zelador.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (quantidadeIndicacoes <= 0) {
            throw new IllegalArgumentException(
                    "A variável 'quantidadeIndicacoes' se encontra menor ou igual a 0."
            );
        }

        return zeladorExistente.bonusIndicacao(quantidadeIndicacoes);

    }

    public double salarioComDescontos(Zelador zelador) {

        if (zelador == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Zelador' se encontra nulo"
            );
        }

        Zelador zeladorExistente = zeladorRepository.findById(zelador.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (zeladorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        return zeladorExistente.salarioComDescontos();

    }

    public double valorPorHora(Zelador zelador) {

        if (zelador == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Zelador' se encontra nulo"
            );
        }

        Zelador zeladorExistente = zeladorRepository.findById(zelador.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (zeladorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        if (zeladorExistente.getHorasTrabalhadas() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'horasTrabalhadas' deste objeto se encontra menor ou igual a 0."
            );
        }

        return zeladorExistente.valorPorHora();

    }

    public double salarioComInsalubridade(Zelador zelador) {

        if (zelador == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Zelador' se encontra nulo"
            );
        }

        Zelador zeladorExistente = zeladorRepository.findById(zelador.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (zeladorExistente.getBonusInsalubridade() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'bonusInsalubridade' deste objeto se encontra menor ou igual a 0."
            );
        }

        if (zeladorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        return zeladorExistente.salarioComInsalubridade();

    }
}

