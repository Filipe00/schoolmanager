package com.projects.schoolmanager.services;

import com.projects.schoolmanager.entities.AlunoMateriaTurma;
import com.projects.schoolmanager.repositories.AlunoMateriaTurmaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AlunoMateriaTurmaService {

    private final AlunoMateriaTurmaRepository alunoMateriaTurmaRepository;

    public AlunoMateriaTurmaService(AlunoMateriaTurmaRepository alunoMateriaTurmaRepository) {
        this.alunoMateriaTurmaRepository = alunoMateriaTurmaRepository;
    }

    @Transactional
    public void adicionarAlunoMateriaTurma(AlunoMateriaTurma alunoMateriaTurma) {

        if (alunoMateriaTurma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'AlunoMateriaTurma' se encontra nulo."
            );
        }

        if (alunoMateriaTurma.getMateria() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'materia' deste objeto 'AlunoMateriaTurma' se encontra nulo."
            );
        }

        if (alunoMateriaTurma.getAluno() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'aluno' deste objeto 'AlunoMateriaTurma' se encontra nulo."
            );
        }

        if (alunoMateriaTurma.getTurma() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'turma' deste objeto 'AlunoMateriaTurma' se encontra nulo."
            );

        }

        if (alunoMateriaTurma.getNota() < 0.0) {
            throw new IllegalArgumentException(
                    "O atributo 'nota' deste objeto 'AlunoMateriaTurma' precisa ser maior ou igual a zero."
            );
        }


        alunoMateriaTurmaRepository.save(alunoMateriaTurma);
    }

    public AlunoMateriaTurma buscarPorId(UUID id) {

        return alunoMateriaTurmaRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "AlunoMateriaTurma não encontrado"
                ));

    }

    @Transactional
    public void atualizarAlunoMateriaTurma(AlunoMateriaTurma alunoMateriaTurma) {

        if (alunoMateriaTurma == null) {
            throw new IllegalArgumentException(
                    "Este objeto se encontra nulo."
            );
        }

        AlunoMateriaTurma alunoMateriaTurmaExistente =
                alunoMateriaTurmaRepository.findById(alunoMateriaTurma.getId()).
                        orElseThrow(() -> new RuntimeException(
                                "AlunoMateriaTurma não encontrado"
                        ));

        alunoMateriaTurmaExistente.setTurma(alunoMateriaTurma.getTurma());
        alunoMateriaTurmaExistente.setMateria(alunoMateriaTurma.getMateria());
        alunoMateriaTurmaExistente.setAluno(alunoMateriaTurma.getAluno());
        alunoMateriaTurmaExistente.setNota(alunoMateriaTurma.getNota());

    }

    @Transactional
    public void deletarAlunoMateriaTurma(UUID id) {

        AlunoMateriaTurma alunoMateriaTurma = alunoMateriaTurmaRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "AlunoMateriaTurma não encontrado."
                ));

        alunoMateriaTurmaRepository.delete(alunoMateriaTurma);

    }

    @Transactional
    public String analiseDeAprovacaoIndividual(AlunoMateriaTurma alunoMateriaTurma) {

        if (alunoMateriaTurma == null) {
            throw new IllegalArgumentException(
                    "Este objeto se encontra nulo."
            );
        }

        AlunoMateriaTurma alunoMateriaTurmaExistente =
                alunoMateriaTurmaRepository.findById(alunoMateriaTurma.getId()).
                        orElseThrow(() -> new RuntimeException(
                                "Este objeto não foi encontrado"
                        ));

        return alunoMateriaTurmaExistente.analiseDeAprovacaoIndividual();
    }
}
