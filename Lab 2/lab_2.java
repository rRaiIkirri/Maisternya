import java.util.Random;

public class lab_2 {
    public static void main(String[] args) {

        System.out.println("Kliuchnik N. P.");

        Random rand = new Random();

        int number = 10000 + rand.nextInt(90000);
        System.out.println("Generated number: " + number);

        String str = String.valueOf(number);

        String result = "";

        for (int i = 0; i < str.length(); i++) {
            if ((i + 1) % 2 == 0) {
                result += str.charAt(i);
            }
        }

        System.out.println("After removing odd digits: " + result);

        if (result.isEmpty()) {
            System.out.println("The result is empty");
        }
    }
}