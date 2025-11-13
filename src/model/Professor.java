package model;

import model.interfaces.Remuneravel;

public class Professor extends Pessoa implements Remuneravel {
    private double salario;
    private String disciplina;

    public Professor(String nome, String cpf, double salario, String disciplina) {
        super(nome, cpf);
        this.salario = salario;
        this.disciplina = disciplina;
    }

    public Professor() {
        super();
    }

    @Override
    public void quemSouEu() {
        System.out.println("Eu sou um professor.");
    }

    @Override
    public void minhaAtividade() {
        System.out.println("Minha atividade é ministrar aulas de " + disciplina + ".");
    }

    @Override
    public double calcularSalario() {
        return this.salario;
    }

    public void aplicarBonus(double percentualBonus) {
        int percentual = 0;
        this.salario *= (1 + percentual / 100);
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }
}
