import java.util.Scanner;
public class Ex7 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int[] A = new int[10];
        int quantidadePares = 0;

        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("A[" + i + "] = ");
            A[i] = entrada.nextInt();


            if (A[i] % 2 == 0) {
                quantidadePares++;
            }
        }

        System.out.println("\nQuantidade de números pares no vetor: " + quantidadePares);

        entrada.close();
    }
}