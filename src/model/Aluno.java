package model;

public class Aluno extends Pessoa {
    private String matricula;

    public Aluno(String nome, String cpf, String matricula) {
        super(nome, cpf);
        this.matricula = matricula;
    }

    public Aluno() {

    }

    @Override
    public void quemSouEu() {
        System.out.println("Eu sou um aluno.");
    }

    @Override
    public void minhaAtividade() {
        System.out.println("Minha atividade é estudar.");
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
