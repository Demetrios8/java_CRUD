import model.Aluno;
import model.Coordenador;
import model.Pessoa;
import model.Professor;
import model.interfaces.Remuneravel;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Escolha o tipo de cadastro:");
        System.out.println("1 - Professor");
        System.out.println("2 - Coordenador");
        System.out.println("3 - Aluno");
        System.out.print("Opção: ");
        int opcao = scanner.nextInt();
        scanner.nextLine(); // limpar buffer

        Pessoa p = null;

        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite o CPF: ");
        String cpf = scanner.nextLine();

        switch (opcao) {
            case 1:
                System.out.print("Digite o salário: ");
                double salario = scanner.nextDouble();
                scanner.nextLine(); // limpar buffer
                System.out.print("Digite a disciplina: ");
                String disciplina = scanner.nextLine();
                p = new Professor(nome, cpf, salario, disciplina);
                break;
            case 2:
                System.out.print("Digite o salário do coordenador: ");
                double salarioCoord = scanner.nextDouble();
                scanner.nextLine(); // limpar buffer
                System.out.print("Digite a disciplina: ");
                String disciplinaCoord = scanner.nextLine();
                System.out.print("Digite o bônus de coordenador: ");
                double bonus = scanner.nextDouble();
                scanner.nextLine(); // limpar buffer
                p = new Coordenador(nome, cpf, salarioCoord, disciplinaCoord, bonus);
                break;
            case 3:
                System.out.print("Digite a matrícula: ");
                String matricula = scanner.nextLine();
                p = new Aluno(nome, cpf, matricula);
                break;
            default:
                System.out.println("Opção inválida!");
                scanner.close();
                return;
        }

        System.out.println("\n=== RESULTADO ===");
        p.quemSouEu();
        p.minhaAtividade();

        // Se for remunerável, executa métodos de remuneração
        if (p instanceof Remuneravel) {
            Remuneravel r = (Remuneravel) p;
            System.out.println("Salário inicial: " + r.calcularSalario());
            System.out.print("Digite o percentual de bônus a aplicar: ");
            double percentualBonus = scanner.nextDouble();
            r.aplicarBonus(percentualBonus);
            System.out.println("Novo salário com bônus: " + r.calcularSalario());
        } else if (p instanceof Aluno) {
            System.out.println("Matrícula: " + ((Aluno) p).getMatricula());
            System.out.println("Alunos não recebem salário.");
        }

        scanner.close();
    }
}
