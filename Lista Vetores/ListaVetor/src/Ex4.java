import java.util.Scanner;
public class Ex4 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] A = new int[10];
        int[] B = new int[10];

        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = entrada.nextInt();
            B[i] = A[i] * i;
        }

        System.out.println("\nVetor A:");
        for (int i = 0; i < 10; i++) {
            System.out.print(A[i] + " ");
        }

        System.out.println("\n\nVetor B (A[i] * i):");
        for (int i = 0; i < 10; i++) {
            System.out.print(B[i] + " ");
        }

        entrada.close();
    }
}