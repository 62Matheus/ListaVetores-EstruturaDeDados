import java.util.Scanner;
public class Ex8 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double[] nota1 = new double[10];
        double[] nota2 = new double[10];
        double[] media = new double[10];

        System.out.println("Digite as notas dos 10 alunos:");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nAluno " + (i + 1) + ":");

            System.out.print("Nota 1: ");
            nota1[i] = entrada.nextDouble();

            while (nota1[i] < 0 || nota1[i] > 10) {
                System.out.print("Nota incorreta! Informe novamente a Nota 1: ");
                nota1[i] = entrada.nextDouble();
            }

            System.out.print("Nota 2: ");
            nota2[i] = entrada.nextDouble();

            while (nota2[i] < 0 || nota2[i] > 10) {
                System.out.print("Nota incorreta! Informe novamente a Nota 2: ");
                nota2[i] = entrada.nextDouble();
            }

            media[i] = (nota1[i] + nota2[i]) / 2;
        }

        System.out.println("\n--- RESULTADOS ---");
        for (int i = 0; i < 10; i++) {
            System.out.print("Aluno " + (i + 1) + " -> Média: " + media[i] + " - Situação: ");

            if (media[i] >= 7) {
                System.out.println("Aluno: Aprovado.");

            } else {
                System.out.println("Aluno: Reprovado.");
            }
        }

        entrada.close();
    }
}