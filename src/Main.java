import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a quantidade de disciplinas: ");
        int quantidade = scanner.nextInt();

        Disciplina[] disciplinas = new Disciplina[quantidade];

        for (int i = 0; i < quantidade; i++) {

            System.out.println();
            System.out.println("Disciplina " + (i + 1));
            System.out.println("1 - Graduação");
            System.out.println("2 - Especialização");
            System.out.print("Digite o tipo: ");

            int tipo = scanner.nextInt();

            if (tipo == 1) {

                System.out.print("Digite a quantidade de notas: ");
                int quantidadeNotas = scanner.nextInt();

                double[] notas = new double[quantidadeNotas];

                for (int j = 0; j < quantidadeNotas; j++) {

                    System.out.print("Digite a nota " + (j + 1) + ": ");
                    notas[j] = scanner.nextDouble();
                }

                disciplinas[i] = new DisciplinaGraduacao(notas);

            } else if (tipo == 2) {

                System.out.print("Digite a quantidade de conceitos: ");
                int quantidadeConceitos = scanner.nextInt();

                String[] conceitos = new String[quantidadeConceitos];

                for (int j = 0; j < quantidadeConceitos; j++) {

                    System.out.print("Digite o conceito " + (j + 1) + " (A, B, C ou D): ");
                    conceitos[j] = scanner.next();
                }

                disciplinas[i] = new DisciplinaEspecializacao(conceitos);

            } else {

                System.out.println("Tipo inválido!");
                i--;
            }
        }

        Aluno aluno = new Aluno(nome, disciplinas);

        System.out.println();
        System.out.println("-------------------------");
        System.out.println("Aluno: " + aluno.getNome());

        if (aluno.aprovado()) {
            System.out.println("Resultado: APROVADO");
        } else {
            System.out.println("Resultado: REPROVADO");
        }

        scanner.close();
    }
}