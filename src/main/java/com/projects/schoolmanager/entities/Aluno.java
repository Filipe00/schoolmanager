package com.projects.schoolmanager.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.projects.schoolmanager.entities.enums.StatusMatricula;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "TB_ALUNO")
public class Aluno {

    @Id
    @GeneratedValue
            (strategy = GenerationType.UUID)
    private UUID id;

    private String nome;
    private String nomePai;
    private String nomeMae;
    private LocalDate dataNascimento;
    private LocalDate dataMatricula;

    @Enumerated(EnumType.STRING)
    private StatusMatricula statusMatricula;

    @ManyToOne
    @JoinColumn(name = "turma_id")
    private Turma turma;

    @JsonIgnore
    @OneToMany(mappedBy = "aluno")
    private Set<AlunoMateriaTurma> alunoMateriaTurmaSet = new HashSet<>();

    public Aluno() {
    }

    public Aluno(String nome, String nomePai,
                 String nomeMae, LocalDate dataNascimento,
                 LocalDate dataMatricula, StatusMatricula statusMatricula,
                 Turma turma, Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.nome = nome;
        this.nomePai = nomePai;
        this.nomeMae = nomeMae;
        this.dataNascimento = dataNascimento;
        this.dataMatricula = dataMatricula;
        this.statusMatricula = statusMatricula;
        this.turma = turma;
        this.alunoMateriaTurmaSet = alunoMateriaTurmaSet;
    }

    public Aluno(UUID id, String nome, String nomePai,
                 String nomeMae, LocalDate dataNascimento, LocalDate dataMatricula,
                 StatusMatricula statusMatricula, Turma turma, Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.id = id;
        this.nome = nome;
        this.nomePai = nomePai;
        this.nomeMae = nomeMae;
        this.dataNascimento = dataNascimento;
        this.dataMatricula = dataMatricula;
        this.statusMatricula = statusMatricula;
        this.turma = turma;
        this.alunoMateriaTurmaSet = alunoMateriaTurmaSet;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNomePai() {
        return nomePai;
    }

    public void setNomePai(String nomePai) {
        this.nomePai = nomePai;
    }

    public String getNomeMae() {
        return nomeMae;
    }

    public void setNomeMae(String nomeMae) {
        this.nomeMae = nomeMae;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public LocalDate getDataMatricula() {
        return dataMatricula;
    }

    public void setDataMatricula(LocalDate dataMatricula) {
        this.dataMatricula = dataMatricula;
    }

    public StatusMatricula getStatusMatricula() {
        return statusMatricula;
    }

    public void setStatusMatricula(StatusMatricula statusMatricula) {
        this.statusMatricula = statusMatricula;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {

        if (this.turma != null) {
            this.turma.getAlunos().remove(this);
        }

        this.turma = turma;

        if (turma != null) {
            turma.getAlunos().add(this);
        }
    }

    public Set<AlunoMateriaTurma> getAlunoMateriaTurmaSet() {
        return alunoMateriaTurmaSet;
    }

    public void setAlunoMateriaTurmaSet(Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.alunoMateriaTurmaSet = alunoMateriaTurmaSet;
    }

    public void adicionarAlunoMateriaTurma(AlunoMateriaTurma alunoMateriaTurma) {
        alunoMateriaTurmaSet.add(alunoMateriaTurma);
        alunoMateriaTurma.setAluno(this);
    }

    public void removerAlunoMateriaTurma(AlunoMateriaTurma alunoMateriaTurma) {
        alunoMateriaTurmaSet.remove(alunoMateriaTurma);
        alunoMateriaTurma.setAluno(null);
    }

    public String toString() {
        return "\nID: " + getId() +
                "\nNOME: " + getNome() +
                "\nDATA DE NASCIMENTO: " + getDataNascimento() +
                "\nTURMA: " + getTurma().getNome();
    }


}
