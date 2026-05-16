import java.util.Random;

public class Main { 
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");

        System.out.println("Kliuchnik N. P.");

        int[][] A = new int[2][3];
        Random rand = new Random();

        System.out.println("\nMatrix A:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                A[i][j] = rand.nextInt(21) - 10;
                System.out.print(A[i][j] + "\t");
            }
            System.out.println();
        }

        int count = 0;
        int product = 1;
        boolean hasNegative = false;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                if (A[i][j] < 0) {
                    count++;
                    product *= A[i][j];
                    hasNegative = true;
                }
            }
        }

        System.out.println("\nNumber of negative elements: " + count);
        if (hasNegative) {
            System.out.println("Product of negative elements: " + product);
        } else {
            System.out.println("There are no negative elements, the product is not calculated.");
        }
    }
}