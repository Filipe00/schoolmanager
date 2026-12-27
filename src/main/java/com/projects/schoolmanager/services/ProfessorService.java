package com.projects.schoolmanager.services;

import com.projects.schoolmanager.entities.Professor;
import com.projects.schoolmanager.entities.Turma;
import com.projects.schoolmanager.repositories.ProfessorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    @Transactional
    public void adicionarProfessor(Professor professor) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "Este objeto se encontra nulo."
            );
        }

        if (professor.getNome() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'nome' deste objeto se encontra nulo."
            );
        }

        if (professor.getDataNascimento() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'dataNascimento' deste objeto se encontra nulo."
            );
        }

        if (professor.getDataContrato() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'dataContrato' deste objeto se encontra nulo."
            );
        }

        if (professor.getSalario() <= 0.0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        if (professor.getHorasTrabalhadas() < 0) {
            throw new IllegalArgumentException(
                    "O atributo 'horasTrabalhadas' deste objeto se encontra menor que 0."
            );
        }

        if (professor.getMateria() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'materia' deste objeto se encontra nulo."
            );
        }

        professorRepository.save(professor);

    }

    public Professor buscarPorId(UUID id) {

        return professorRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                                "Este objeto não foi encontrado."
                        )
                );

    }

    @Transactional
    public void atualizarProfessor(Professor professor) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        professorExistente.setNome(professor.getNome());
        professorExistente.setDataNascimento(professor.getDataNascimento());
        professorExistente.setDescricao(professor.getDescricao());
        professorExistente.setDataContrato(professor.getDataContrato());
        professorExistente.setSalario(professor.getSalario());
        professorExistente.setHorasTrabalhadas(professor.getHorasTrabalhadas());
        professorExistente.setPossuiVA(professor.isPossuiVA());
        professorExistente.setValorVA(professor.getValorVA());
        professorExistente.setPossuiVT(professor.isPossuiVT());
        professorExistente.setValorVT(professor.getValorVT());

        professorExistente.setMateria(professor.getMateria());

    }

    @Transactional
    public void deletarProfessor(UUID id) {

        Professor professor = professorRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        professorRepository.delete(professor);

    }

    @Transactional
    public void adicionarTurma(Professor professor, Turma turma) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (turma == null) {
            throw new IllegalArgumentException(
                    "Este objeto se encontra nulo."
            );
        }

        if (turma.getNome() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'nome' deste objeto se encontra nulo."
            );
        }

        professorExistente.adicionarTurma(turma);

    }

    @Transactional
    public void removerTurma(Professor professor, Turma turma) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        professorExistente.removerTurma(turma);

    }

    public double descontoVA(Professor professor) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (professorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        return professorExistente.descontoVA();

    }

    public double descontoVT(Professor professor) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (professorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        return professorExistente.descontoVT();

    }

    public double bonusIndicacao(Professor professor, int quantidadeIndicacoes) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (quantidadeIndicacoes <= 0) {
            throw new IllegalArgumentException(
                    "A variável 'quantidadeIndicacoes' se encontra menor ou igual a 0."
            );
        }

        return professorExistente.bonusIndicacao(quantidadeIndicacoes);

    }

    public double salarioComDescontos(Professor professor) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (professorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        return professorExistente.salarioComDescontos();

    }

    public double valorPorHora(Professor professor) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (professorExistente.getSalario() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'salario' deste objeto se encontra menor ou igual a 0."
            );
        }

        if (professorExistente.getHorasTrabalhadas() <= 0) {
            throw new IllegalArgumentException(
                    "O atributo 'horasTrabalhadas' deste objeto se encontra menor ou igual a 0."
            );
        }

        return professorExistente.valorPorHora();

    }

    public double bonusSubstituto(Professor professor, int diasComoSubstituto) {

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Professor' se encontra nulo"
            );
        }

        Professor professorExistente = professorRepository.findById(professor.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (diasComoSubstituto <= 0) {
            throw new IllegalArgumentException(
                    "A variável 'diasComoSubstituto' se encontra menor ou igual a 0."
            );
        }

        return professorExistente.bonusSubstituto(diasComoSubstituto);

    }

}
