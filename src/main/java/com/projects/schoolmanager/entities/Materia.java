package com.projects.schoolmanager.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.*;

@Entity
@Table(name = "TB_MATERIA")
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String nome;
    private String descricao;

    @JsonIgnore
    @ManyToMany
    private Set<Turma> turmas = new HashSet<>();

    @JsonIgnore
    @OneToMany (mappedBy = "materia")
    private Set<Professor> professores = new HashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy = "materia")
    private Set<AlunoMateriaTurma> alunoMateriaTurmaSet = new HashSet<>();

    public Materia() {
    }

    public Materia(String nome, String descricao, Set<Turma> turmas, Set<Professor> professores, Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.nome = nome;
        this.descricao = descricao;
        this.turmas = turmas;
        this.professores = professores;
        this.alunoMateriaTurmaSet = alunoMateriaTurmaSet;
    }

    public Materia(UUID id, String nome, String descricao, Set<Turma> turmas, Set<Professor> professores, Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.turmas = turmas;
        this.professores = professores;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Set<Turma> getTurmas() {
        return turmas;
    }

    public void setTurmas(Set<Turma> turmas) {
        this.turmas = turmas;
    }

    public Set<Professor> getProfessores() {
        return professores;
    }

    public void setProfessores(Set<Professor> professores) {
        this.professores = professores;
    }

    public Set<AlunoMateriaTurma> getAlunoMateriaTurmaSet() {
        return alunoMateriaTurmaSet;
    }

    public void setAlunoMateriaTurmaSet(Set<AlunoMateriaTurma> alunoMateriaTurmaSet) {
        this.alunoMateriaTurmaSet = alunoMateriaTurmaSet;
    }

    public void adicionarTurma(Turma turma) {
        turmas.add(turma);
        turma.getMaterias().add(this);
    }

    public void removerTurma(Turma turma) {
        turmas.remove(turma);
        turma.getMaterias().remove(this);
    }

    public void adicionarProfessor(Professor professor) {
        professores.add(professor);
        professor.setMateria(this);
    }

    public void removerProfessor(Professor professor) {
        professores.remove(professor);
        professor.setMateria(null);
    }

    public void adicionarAlunoMateriaTurma(AlunoMateriaTurma alunoMateriaTurma) {
        alunoMateriaTurmaSet.add(alunoMateriaTurma);
        alunoMateriaTurma.setMateria(this);
    }

    public void removerAlunoMateriaTurma(AlunoMateriaTurma alunoMateriaTurma) {
        alunoMateriaTurmaSet.remove(alunoMateriaTurma);
        alunoMateriaTurma.setMateria(null);
    }

    public List<String> analiseDeAprovacaoPorMateria() {
        List<String> resultados = new ArrayList<>();

        for (AlunoMateriaTurma alunoMateriaTurma : alunoMateriaTurmaSet) {
            resultados.add(alunoMateriaTurma.analiseDeAprovacaoIndividual());
        }

        return resultados;
    }
}
