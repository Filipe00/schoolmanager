package com.projects.schoolmanager.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "TB_ALUNO_MATERIA_TURMA")
public class AlunoMateriaTurma {

    private static final double MEDIA = 6.0;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne
    @JoinColumn(name = "materia_id")
    private Materia materia;

    @ManyToOne
    @JoinColumn(name = "turma_id")
    private Turma turma;

    private double nota;

    public AlunoMateriaTurma() {
    }

    public AlunoMateriaTurma(Aluno aluno, Materia materia, Turma turma, double nota) {
        this.aluno = aluno;
        this.materia = materia;
        this.turma = turma;
        this.nota = nota;
    }

    public AlunoMateriaTurma(UUID id, Aluno aluno, Materia materia, Turma turma, double nota) {
        this.id = id;
        this.aluno = aluno;
        this.materia = materia;
        this.turma = turma;
        this.nota = nota;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {

       if (this.aluno != null) {
           this.aluno.getAlunoMateriaTurmaSet().remove(this);
       }

       this.aluno = aluno;

       if (aluno != null) {
           aluno.getAlunoMateriaTurmaSet().add(this);
       }
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {

        if (this.materia != null) {
            this.materia.getAlunoMateriaTurmaSet().remove(this);
        }

        this.materia = materia;

        if (materia != null) {
            materia.getAlunoMateriaTurmaSet().add(this);
        }
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {

        if (this.turma != null) {
            this.turma.getAlunoMateriaTurmaSet().remove(this);
        }

        this.turma = turma;

        if (turma != null) {
            turma.getAlunoMateriaTurmaSet().add(this);
        }
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public String analiseDeAprovacaoIndividual() {

        if (nota < MEDIA) {
              return "ALUNO: " + getAluno().getNome() +
                              "\nNOTA: " + getNota() +
                      "\nSITUAÇÃO = RECUPERAÇÃO\n";
        }

        else {
            return "ALUNO: " + getAluno().getNome() +
                    "\nNOTA: " + getNota() +
                    "\nSITUAÇÃO = APROVADO\n";
        }

    }

}
