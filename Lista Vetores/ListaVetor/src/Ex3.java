import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] A = new int[15];
        double[] B = new double[15];

        System.out.println("Digite 15 números inteiros:");
        for (int i = 0; i < 15; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = entrada.nextInt();
            B[i] = Math.sqrt(A[i]);
        }

        System.out.println("\nVetor A:");
        for (int i = 0; i < 15; i++) {
            System.out.print(A[i] + " ");
        }

        System.out.println("\n\nVetor B (raiz quadrada de A):");
        for (int i = 0; i < 15; i++) {
            System.out.printf("%.2f ", B[i]);
        }

        entrada.close();
    }
}