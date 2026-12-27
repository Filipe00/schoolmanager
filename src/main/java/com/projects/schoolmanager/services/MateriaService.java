package com.projects.schoolmanager.services;

import com.projects.schoolmanager.entities.AlunoMateriaTurma;
import com.projects.schoolmanager.entities.Materia;
import com.projects.schoolmanager.entities.Professor;
import com.projects.schoolmanager.entities.Turma;
import com.projects.schoolmanager.repositories.MateriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MateriaService {

    private final MateriaRepository materiaRepository;

    public MateriaService(MateriaRepository materiaRepository) {
        this.materiaRepository = materiaRepository;
    }

    @Transactional
    public void adicionarMateria(Materia materia) {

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

        materiaRepository.save(materia);

    }

    public Materia buscarPorId(UUID id) {

        return materiaRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "Materia não encontrada"
                ));

    }


    @Transactional
    public void atualizarMateria(Materia materia) {

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        Materia materiaExistente =
                materiaRepository.findById(materia.getId()).
                        orElseThrow(() -> new RuntimeException(
                                "Materia não encontrada"
                        ));

        materiaExistente.setNome(materia.getNome());
        materiaExistente.setDescricao(materia.getDescricao());

    }

    @Transactional
    public void deletarMateria(UUID id) {

        Materia materia = materiaRepository.findById(id).
                orElseThrow(() -> new RuntimeException(
                        "Materia não encontrada"
                ));

        materiaRepository.delete(materia);

    }

    @Transactional
    public void adicionarTurma(Materia materia, Turma turma) {

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        Materia materiaExistente = materiaRepository.findById(materia.getId()).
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

        materiaExistente.adicionarTurma(turma);

    }

    @Transactional
    public void removerTurma(Materia materia, Turma turma) {

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        Materia materiaExistente = materiaRepository.findById(materia.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (turma == null) {
            throw new IllegalArgumentException(
                    "Este objeto se encontra nulo."
            );
        }

        materiaExistente.removerTurma(turma);

    }

    @Transactional
    public void adicionarProfessor(Materia materia, Professor professor) {

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        Materia materiaExistente = materiaRepository.findById(materia.getId()).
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

        materiaExistente.adicionarProfessor(professor);

    }

    @Transactional
    public void removerProfessor(Materia materia, Professor professor) {

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        Materia materiaExistente = materiaRepository.findById(materia.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (professor == null) {
            throw new IllegalArgumentException(
                    "Este objeto se encontra nulo."
            );
        }

        materiaExistente.removerProfessor(professor);

    }

    @Transactional
    public void adicionarAlunoMateriaTurma(Materia materia, AlunoMateriaTurma alunoMateriaTurma) {

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        Materia materiaExistente = materiaRepository.findById(materia.getId()).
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
                    "O atributo 'turma' deste objeto 'AlunoMateriaTurma' se encontra nulo."
            );

        }

        if (alunoMateriaTurma.getNota() < 0.0) {
            throw new IllegalArgumentException(
                    "O atributo 'nota' do objeto 'AlunoMateriaTurma' precisa ser maior ou igual a zero."
            );
        }

        materiaExistente.adicionarAlunoMateriaTurma(alunoMateriaTurma);

    }

    @Transactional
    public void removerAlunoMateriaTurma(Materia materia, AlunoMateriaTurma alunoMateriaTurma) {

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        Materia materiaExistente = materiaRepository.findById(materia.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        if (alunoMateriaTurma == null) {
            throw new IllegalArgumentException(
                    "Este objeto se encontra nulo."
            );
        }

        materiaExistente.removerAlunoMateriaTurma(alunoMateriaTurma);

    }

    @Transactional
    public List<String> analiseDeAprovacaoPorMateria(Materia materia) {

        if (materia == null) {
            throw new IllegalArgumentException(
                    "O objeto 'Materia' se encontra nulo"
            );
        }

        Materia materiaExistente = materiaRepository.findById(materia.getId()).
                orElseThrow(() -> new RuntimeException(
                        "Este objeto não foi encontrado."
                ));

        return materiaExistente.analiseDeAprovacaoPorMateria();
    }
}
