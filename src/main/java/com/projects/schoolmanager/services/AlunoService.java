package com.projects.schoolmanager.services;

import com.projects.schoolmanager.entities.Aluno;
import com.projects.schoolmanager.entities.AlunoMateriaTurma;
import com.projects.schoolmanager.repositories.AlunoRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    @Transactional
    public void adicionarAluno(Aluno aluno) {

        if (aluno == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Aluno' se encontra nulo"
            );
        }

        if (aluno.getNome() == null || aluno.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O atributo 'nome' deste objeto 'Aluno' se encontra nulo"
            );
        }

        if (aluno.getDataNascimento() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'dataNascimento' deste objeto 'Aluno' se encontra nulo"
            );
        }

        if (aluno.getDataMatricula() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'dataMatricula' deste objeto 'Aluno' se encontra nulo"
            );
        }

        if (aluno.getDataMatricula().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "O atributo 'dataMatricula' deste objeto 'Aluno' está incoerente"
            );
        }

        alunoRepository.save(aluno);
    }

    public Aluno buscarPorId(UUID id) {

        return alunoRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "Aluno não encontrado"
                ));

    }

    @Transactional
    public void atualizarAluno(Aluno aluno) {

        if (aluno == null) {
            throw new NullPointerException(
                    "O objeto 'Aluno' se encontra nulo"
            );
        }

        Aluno alunoExistente =
                alunoRepository.findById(aluno.getId()).
                        orElseThrow(() -> new RuntimeException(
                                "Aluno não encontrado"
                        ));

        alunoExistente.setNome(aluno.getNome());
        alunoExistente.setNomePai(aluno.getNomePai());
        alunoExistente.setNomeMae(aluno.getNomeMae());
        alunoExistente.setDataNascimento(aluno.getDataNascimento());
        alunoExistente.setDataMatricula(aluno.getDataMatricula());
        alunoExistente.setStatusMatricula(aluno.getStatusMatricula());
        alunoExistente.setTurma(aluno.getTurma());

    }

    @Transactional
    public void deletarAluno(UUID id) {

        Aluno aluno = alunoRepository.findById(id).
                        orElseThrow(() -> new RuntimeException(
                                "Aluno não encontrado"
                        ));

        alunoRepository.delete(aluno);
    }

    @Transactional
    public void adicionarAlunoMateriaTurma(Aluno aluno, AlunoMateriaTurma alunoMateriaTurma) {

        if (aluno == null) {
            throw new NullPointerException(
                    "O objeto 'Aluno' se encontra nulo"
            );
        }

        Aluno alunoExistente = alunoRepository.findById(aluno.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (alunoMateriaTurma == null) {
            throw new NullPointerException(
                    "O objeto 'AlunoMateriaTurma' se encontra nulo."
            );
        }

        if (alunoMateriaTurma.getMateria() == null) {
            throw new NullPointerException(
                    "O atributo 'materia' deste objeto 'AlunoMateriaTurma' se encontra nulo."
            );
        }

        if (alunoMateriaTurma.getAluno() == null) {
            throw new NullPointerException(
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

        alunoExistente.adicionarAlunoMateriaTurma(alunoMateriaTurma);

    }

    @Transactional
    public void removerAlunoMateriaTurma(Aluno aluno, AlunoMateriaTurma alunoMateriaTurma) {

        if (aluno == null) {
            throw new NullPointerException(
                    "O objeto 'Aluno' se encontra nulo"
            );
        }

        Aluno alunoExistente = alunoRepository.findById(aluno.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (alunoMateriaTurma == null) {
            throw new NullPointerException(
                    "Este objeto se encontra nulo."
            );
        }

        alunoExistente.removerAlunoMateriaTurma(alunoMateriaTurma);

    }

}
