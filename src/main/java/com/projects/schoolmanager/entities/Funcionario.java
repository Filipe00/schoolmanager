package com.projects.schoolmanager.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@MappedSuperclass
public class Funcionario {

    @Id
    @GeneratedValue
            (strategy = GenerationType.UUID)
    private UUID id;

    private String nome;
    private LocalDate dataNascimento;
    private String descricao;
    private LocalDate dataContrato;
    private double salario;
    private int horasTrabalhadas;
    private boolean possuiVA;
    private double valorVA;
    private boolean possuiVT;
    private double valorVT;

    public Funcionario() {
    }

    public Funcionario(String nome, LocalDate dataNascimento,
                       String descricao, LocalDate dataContrato,
                       double salario, int horasTrabalhadas,
                       boolean valeTransporte, double valorVT,
                       boolean valeAlimentacao, double valorVA) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.descricao = descricao;
        this.dataContrato = dataContrato;
        this.salario = salario;
        this.horasTrabalhadas = horasTrabalhadas;
        this.possuiVT = valeTransporte;
        this.valorVT = valorVT;
        this.possuiVA = valeAlimentacao;
        this.valorVA = valorVA;
    }

    public Funcionario(UUID id, String nome,
                       LocalDate dataNascimento, String descricao,
                       LocalDate dataContrato, double salario,
                       int horasTrabalhadas, boolean valeTransporte,
                       double valorVT, boolean valeAlimentacao, double valorVA) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.descricao = descricao;
        this.dataContrato = dataContrato;
        this.salario = salario;
        this.horasTrabalhadas = horasTrabalhadas;
        this.possuiVT = valeTransporte;
        this.valorVT = valorVT;
        this.possuiVA = valeAlimentacao;
        this.valorVA = valorVA;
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

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataContrato() {
        return dataContrato;
    }

    public void setDataContrato(LocalDate dataContrato) {
        this.dataContrato = dataContrato;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public void setHorasTrabalhadas(int horasTrabalhadas) {
        this.horasTrabalhadas = horasTrabalhadas;
    }

    public boolean isPossuiVT() {
        return possuiVT;
    }

    public void setPossuiVT(boolean possuiVT) {
        this.possuiVT = possuiVT;
    }

    public double getValorVT() {
        return valorVT;
    }

    public void setValorVT(double valorVT) {
        this.valorVT = valorVT;
    }

    public boolean isPossuiVA() {
        return possuiVA;
    }

    public void setPossuiVA(boolean possuiVA) {
        this.possuiVA = possuiVA;
    }

    public double getValorVA() {
        return valorVA;
    }

    public void setValorVA(double valorVA) {
        this.valorVA = valorVA;
    }

    public double descontoVA() {
        return salario * 0.15;
    }

    public double descontoVT() {
        return salario * 0.1;
    }

    public double bonusIndicacao(int quantidadeIndicacoes) {
        double bonus = 0;

        for (int i = 0; i < quantidadeIndicacoes; i++) {
            bonus += (salario * 0.1);
        }

        return bonus;
    }

    public double salarioComDescontos() {
        double salarioFinal = salario;

        if (possuiVA) {
            salarioFinal -= descontoVA();
        }

        if (possuiVT) {
            salarioFinal -= descontoVT();
        }

        return salarioFinal;
    }

    public double valorPorHora() {
        return getSalario() / horasTrabalhadas;
    }

    public String toString() {
        return "\nID: " + getId() +
                "\nNOME: " + getNome() +
                "\nDATA DE NASCIMENTO: " + getDataNascimento() +
                "\nDESCRIÇÃO: " + getDescricao() +
                "\nDATA DE CONTRATO: " + getDataContrato() +
                "\nSALÁRIO BRUTO: " + getSalario() +
                "\nHORAS TRABALHADAS:" + getHorasTrabalhadas() +
                "\nPOSSUI VA: " + isPossuiVA() +
                "\nVALOR DO VA: " + getValorVA() +
                "\nPOSSUI VT: " + isPossuiVT() +
                "\nVALOR DO VT: " + getValorVT() +
                "\nSALÁRIO COM DESCONTOS: " + salarioComDescontos() + "\n";

    }
}
