import java.util.Scanner;
public class Ex6 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] A = new int[10];
        int[] B = new int[10];
        int[] C = new int[10];

        System.out.println("Digite os 10 elementos do vetor A:");
        for (int i = 0; i < 10; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = entrada.nextInt();
        }

        System.out.println("\nDigite os 10 elementos do vetor B:");
        for (int i = 0; i < 10; i++) {
            System.out.print("B[" + i + "] = ");
            B[i] = entrada.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            C[i] = A[i] * B[i];
        }

        System.out.println("\nVetor C (A[i] * B[i]):");
        for (int i = 0; i < 10; i++) {
            System.out.println("C[" + i + "] = " + C[i]);

        }

        entrada.close();
    }
}