package com.projects.schoolmanager.services;

import com.projects.schoolmanager.entities.*;
import com.projects.schoolmanager.repositories.TurmaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    @Transactional
    public void adicionarTurma(Turma turma) {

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

        turmaRepository.save(turma);

    }

    public Turma buscarPorId(UUID id) {

        return turmaRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

    }

    @Transactional
    public void atualizarTurma(Turma turma) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        turmaExistente.setNome(turma.getNome());
        turmaExistente.setAtivada(turma.isAtivada());

    }

    @Transactional
    public void deletarTurma(UUID id) {

        Turma turma = turmaRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        turmaRepository.delete(turma);

    }

    @Transactional
    public void adicionarAluno(Turma turma, Aluno aluno) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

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

        turmaExistente.adicionarAluno(aluno);

    }

    @Transactional
    public void removerAluno(Turma turma, Aluno aluno) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (aluno == null) {
            throw new IllegalArgumentException(
                    "O objeto 'aluno' se encontra nulo"
            );
        }

        turmaExistente.removerAluno(aluno);

    }

    @Transactional
    public void adicionarProfessor(Turma turma, Professor professor) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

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

        turmaExistente.adicionarProfessor(professor);

    }

    @Transactional
    public void removerProfessor(Turma turma, Professor professor) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (professor == null) {
            throw new IllegalArgumentException(
                    "O objeto 'professor' se encontra nulo."
            );
        }

        turmaExistente.removerProfessor(professor);

    }

    @Transactional
    public void adicionarMateria(Turma turma, Materia materia) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo."
            );
        }

        if (materia.getNome() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'nome' deste objeto 'Materia' se encontra nulo."
            );
        }

        if (materia.getDescricao() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'descricao' deste objeto 'Materia' se encontra nulo."
            );
        }

        if (materia.getProfessores() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'professores' deste objeto 'Materia' se encontra nulo."
            );
        }

        if (materia.getTurmas() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'turmas' deste objeto 'Materia' se encontra nulo."
            );
        }

        if (materia.getAlunoMateriaTurmaSet() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'alunoMateriaTurmaSet' deste objeto 'Materia' se encontra nulo."
            );
        }

        turmaExistente.adicionarMateria(materia);

    }

    @Transactional
    public void removerMateria(Turma turma, Materia materia) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        turmaExistente.removerMateria(materia);

    }

    @Transactional
    public void adicionarAlunoMateriaTurma(Turma turma, AlunoMateriaTurma alunoMateriaTurma) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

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
                    "O atributo 'turma' do objeto 'AlunoMateriaTurma' se encontra nulo, "
            );

        }

        if (alunoMateriaTurma.getNota() < 0.0) {
            throw new IllegalArgumentException(
                    "O atributo 'nota' deste objeto 'AlunoMateriaTurma' precisa ser maior ou igual a zero."
            );
        }

        turmaExistente.adicionarAlunoMateriaTurma(alunoMateriaTurma);

    }

    @Transactional
    public void removerAlunoMateriaTurma(Turma turma, AlunoMateriaTurma alunoMateriaTurma) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (alunoMateriaTurma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'AlunoMateriaTurma' se encontra nulo."
            );
        }

        turmaExistente.removerAlunoMateriaTurma(alunoMateriaTurma);

    }

    @Transactional
    public List<String> analiseDeAprovacaoPorTurma(Turma turma) {

        if (turma == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Turma' se encontra nulo"
            );
        }

        Turma turmaExistente = turmaRepository.findById(turma.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (turmaExistente.getAlunoMateriaTurmaSet() == null) {
            throw new IllegalArgumentException(
                    "O atributo 'alunoMateriaTurmaSet' deste objeto se encontra nulo."
            );

        }

        return turmaExistente.analiseDeAprovacaoPorTurma();

    }
}
