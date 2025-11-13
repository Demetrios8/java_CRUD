package model;

public class Coordenador extends Professor {
    private double bonusCoordenador;

    public Coordenador(String nome, String cpf, double salario, String disciplinac, double bonusCoordenador) {
        super(nome, cpf, salario, disciplinac);
        this.bonusCoordenador = bonusCoordenador;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + bonusCoordenador;
    }

    @Override
    public void quemSouEu() {
        System.out.println("Eu sou um coordenador.");
    }

    @Override
    public void minhaAtividade() {
        System.out.println("Minha atividade é coordenar o curso de:" +);
    }

    public double getBonusCoordenador() {
        return bonusCoordenador;
    }

    public void setBonusCoordenador(double bonusCoordenador) {
        this.bonusCoordenador = bonusCoordenador;
    }
}
