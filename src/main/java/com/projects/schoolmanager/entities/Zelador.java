package com.projects.schoolmanager.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "TB_ZELADOR")
public class Zelador extends Funcionario {

    private boolean insalubridade;
    private double bonusInsalubridade;

    public Zelador() {
    }

    public Zelador(String nome, LocalDate dataNascimento, String descricao,
                   LocalDate dataContrato, double salario, int horasTrabalhadas,
                   boolean valeTransporte, double valorVT, boolean valeAlimentacao,
                   double valorVA, boolean insalubridade, double bonusInsalubridade) {
        super(nome, dataNascimento,
                descricao, dataContrato,
                salario, horasTrabalhadas,
                valeTransporte, valorVT,
                valeAlimentacao, valorVA);
        this.insalubridade = insalubridade;
        this.bonusInsalubridade = bonusInsalubridade;
    }

    public Zelador(UUID id, String nome, LocalDate dataNascimento,
                   String descricao, LocalDate dataContrato, double salario,
                   int horasTrabalhadas, boolean valeTransporte, double valorVT,
                   boolean valeAlimentacao, double valorVA, boolean insalubridade, double bonusInsalubridade) {
        super(id, nome,
                dataNascimento, descricao,
                dataContrato, salario,
                horasTrabalhadas, valeTransporte,
                valorVT, valeAlimentacao, valorVA);
        this.insalubridade = insalubridade;
        this.bonusInsalubridade = bonusInsalubridade;
    }

    public boolean isInsalubridade() {
        return insalubridade;
    }

    public void setInsalubridade(boolean insalubridade) {
        this.insalubridade = insalubridade;
    }

    public double getBonusInsalubridade() {
        return bonusInsalubridade;
    }

    public void setBonusInsalubridade(double bonusInsalubridade) {
        this.bonusInsalubridade = bonusInsalubridade;
    }

    public double salarioComInsalubridade() {

        if(insalubridade) {
            return salarioComDescontos() + bonusInsalubridade;
        }

        return salarioComDescontos();
    }

    @Override
    public String toString() {
        return "\nCARGO: ZELADOR" +
                super.toString() +
                "\nSALÁRIO COM POSSÍVEL BÔNUS DE INSALUBRIDADE: " + salarioComInsalubridade() + "\n";
    }
}

