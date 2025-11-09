import java.util.Scanner;
public class Ex1 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] A = new int[5];
        int[] B = new int[5];

        System.out.println("Informe os 5 elementos do vetor A:");

        for (int i = 0; i < 5; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = entrada.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            B[i] = A[i];
        }

        System.out.println("\nVetor A:");
        for (int i = 0; i < 5; i++) {
            System.out.print(A[i] + " ");
        }

        System.out.println("\n\nVetor B (cópia de A):");
        for (int i = 0; i < 5; i++) {
            System.out.print(B[i] + " ");
        }

        entrada.close();
    }
}