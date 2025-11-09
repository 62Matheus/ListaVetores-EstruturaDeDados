import java.util.Scanner;
public class Ex2 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] A = new int[8];
        int[] B = new int[8];

        System.out.println("Informe os 8 elementos do vetor A:");

        for (int i = 0; i < 8; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = entrada.nextInt();
        }

        for (int i = 0; i < 8; i++) {
            B[i] = A[i] * 2;
        }

        System.out.println("\nVetor A:");
        for (int i = 0; i < 8; i++) {
            System.out.print(A[i] + " ");
        }

        System.out.println("\n\nVetor B (A[i] * 2):");
        for (int i = 0; i < 8; i++) {
            System.out.print(B[i] + " ");
        }

        entrada.close();
    }
}