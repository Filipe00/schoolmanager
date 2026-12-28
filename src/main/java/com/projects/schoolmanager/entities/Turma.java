package com.projects.schoolmanager.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.*;

@Entity
@Table(name = "TB_TURMA")
public class Turma {

    @Id
    @GeneratedValue
            (strategy = GenerationType.UUID)
    private UUID id;
    private String nome;
    private boolean ativada;

    @JsonIgnore
    @OneToMany(mappedBy = "turma")
    private Set<Aluno> alunos = new HashSet<>();

    @JsonIgnore
    @ManyToMany(mappedBy = "turmas")
    private Set<Professor> professores = new HashSet<>();

    @JsonIgnore
    @ManyToMany(mappedBy = "turmas")
    private Set<Materia> materias = new HashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy = "turma")
    private Set<AlunoMateriaTurma> alunoMateriaTurmaSet = new HashSet<>();

    public Turma() {
    }

    public Turma(String nome, boolean ativada, Set<Aluno> alunos,
                 Set<Professor> professores, Set<Materia> materias,
                 Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.nome = nome;
        this.ativada = ativada;
        this.alunos = alunos;
        this.professores = professores;
        this.materias = materias;
        this.alunoMateriaTurmaSet = alunoMateriaTurmaSet;
    }

    public Turma(UUID id, String nome,
                 boolean ativada, Set<Aluno> alunos,
                 Set<Professor> professores, Set<Materia> materias,
                 Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.id = id;
        this.nome = nome;
        this.ativada = ativada;
        this.alunos = alunos;
        this.professores = professores;
        this.materias = materias;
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

    public boolean isAtivada() {
        return ativada;
    }

    public void setAtivada(boolean ativada) {
        this.ativada = ativada;
    }

    public Set<Aluno> getAlunos() {
        return alunos;
    }

    public void setAlunos(Set<Aluno> alunos) {
        this.alunos = alunos;
    }

    public Set<Professor> getProfessores() {
        return professores;
    }

    public void setProfessores(Set<Professor> professores) {
        this.professores = professores;
    }

    public Set<Materia> getMaterias() {
        return materias;
    }

    public void setMaterias(Set<Materia> materias) {
        this.materias = materias;
    }

    public Set<AlunoMateriaTurma> getAlunoMateriaTurmaSet() {
        return alunoMateriaTurmaSet;
    }

    public void setAlunoMateriaTurmaSet(Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.alunoMateriaTurmaSet = alunoMateriaTurmaSet;
    }

    public void adicionarAluno(Aluno aluno) {
        alunos.add(aluno);
        aluno.setTurma(this);
    }

    public void removerAluno(Aluno aluno) {
        alunos.remove(aluno);
        aluno.setTurma(null);
    }

    public void adicionarProfessor(Professor professor) {
        professores.add(professor);
        professor.getTurmas().add(this);
    }

    public void removerProfessor(Professor professor) {
        professores.remove(professor);
        professor.getTurmas().remove(this);
    }

    public void adicionarMateria(Materia materia) {
        materias.add(materia);
        materia.getTurmas().add(this);
    }

    public void removerMateria(Materia materia) {
        materias.remove(materia);
        materia.getTurmas().remove(this);
    }

    public void adicionarAlunoMateriaTurma(AlunoMateriaTurma alunoMateriaTurma) {
        alunoMateriaTurmaSet.add(alunoMateriaTurma);
        alunoMateriaTurma.setTurma(this);
    }

    public void removerAlunoMateriaTurma(AlunoMateriaTurma alunoMateriaTurma) {
        alunoMateriaTurmaSet.remove(alunoMateriaTurma);
        alunoMateriaTurma.setTurma(null);
    }

    public List<String> analiseDeAprovacaoPorTurma() {
        List<String> resultados = new ArrayList<>();

        for (AlunoMateriaTurma alunoMateriaTurma : alunoMateriaTurmaSet) {
            resultados.add(alunoMateriaTurma.analiseDeAprovacaoIndividual());
        }

        return resultados;
    }

    @Override
    public String toString() {
        return "\nID: " + getId() +
                "\nNOME DA TURMA: " + getNome() +
                "\nATIVADA: " + isAtivada() + "\n";
    }
}
