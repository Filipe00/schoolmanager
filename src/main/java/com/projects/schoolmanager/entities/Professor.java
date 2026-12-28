package com.projects.schoolmanager.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "TB_PROFESSOR")
public class Professor extends Funcionario{

    @JsonIgnore
    @ManyToMany
    private Set<Turma> turmas = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "materia_id")
    private Materia materia;

    public Professor() {
    }

    public Professor(String nome, LocalDate dataNascimento,
                     String descricao, LocalDate dataContrato,
                     double salario, int horasTrabalhadas,
                     boolean valeTransporte, double valorVT,
                     boolean valeAlimentacao, double valorVA,
                     Set<Turma> turmas, Materia materia) {
        super(nome, dataNascimento,
                descricao, dataContrato,
                salario, horasTrabalhadas,
                valeTransporte, valorVT,
                valeAlimentacao, valorVA);
        this.turmas = turmas;
        this.materia = materia;
    }

    public Professor(UUID id, String nome,
                     LocalDate dataNascimento, String descricao,
                     LocalDate dataContrato, double salario,
                     int horasTrabalhadas, boolean valeTransporte,
                     double valorVT, boolean valeAlimentacao,
                     double valorVA, Set<Turma> turmas, Materia materia) {
        super(id, nome,
                dataNascimento, descricao,
                dataContrato, salario,
                horasTrabalhadas, valeTransporte,
                valorVT, valeAlimentacao, valorVA);
        this.turmas = turmas;
        this.materia = materia;
    }

    public Set<Turma> getTurmas() {
        return turmas;
    }

    public void setTurmas(Set<Turma> turmas) {
        this.turmas = turmas;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {

        if(this.materia != null) {
            this.materia.getProfessores().remove(this);
        }

        this.materia = materia;

        if (materia != null) {
            materia.getProfessores().add(this);
        }
    }

    public void adicionarTurma(Turma turma) {
        turmas.add(turma);
        turma.getProfessores().add(this);
    }

    public void removerTurma(Turma turma) {
        turmas.remove(turma);
        turma.getProfessores().remove(this);
    }

    public double bonusSubstituto(int diasComoSubstituto) {
        double bonus = 0;

        for (int i = 0; i < diasComoSubstituto; i++) {
            bonus += (getSalario() * 0.05);
        }

        return bonus;
    }

    @Override
    public String toString() {
        return "\nCARGO: PROFESSOR" +
                super.toString();
    }
}
