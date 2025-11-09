import java.util.Scanner;
public class Ex9 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double[] conversoes = new double[20];
        double cotacao;

        System.out.print("Informe a cotação atual do dólar (U$ -> R$): ");
        cotacao = entrada.nextDouble();

        for (int i = 0; i < 20; i++) {
            conversoes[i] = cotacao * (i + 1);
        }

        System.out.println("\n--- Conversões de Dólar para Real ---");
        for (int i = 0; i < 20; i++) {
            System.out.printf("%2d dólar(es) = R$ %.2f%n", (i + 1), conversoes[i]);
        }

        entrada.close();
    }
}