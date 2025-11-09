public class Ex10 {
    public static void main(String[] args) {

        int[] A = new int[10];
        int cont0 = 0, cont1 = 0;

        for (int i = 0; i < 10; i++) {
            A[i] = (int) Math.round(Math.random() * 1);

            if (A[i] == 0) {
                cont0++;

            } else {
                cont1++;
            }
        }

        System.out.print("Vetor A: ");
        for (int i = 0; i < 10; i++) {
            System.out.print(A[i] + " ");
        }

        double perc0 = (cont0 / 10.0) * 100;
        double perc1 = (cont1 / 10.0) * 100;

        System.out.printf("%n%nPercentual de 0's: %.1f%%", perc0);
        System.out.printf("%nPercentual de 1's: %.1f%%%n", perc1);
    }
}