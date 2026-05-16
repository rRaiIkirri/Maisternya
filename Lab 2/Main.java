import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {

        Random random = new Random();

        int number1 = 10000 + random.nextInt(90000);
        int number2 = 10000 + random.nextInt(90000);
        int number3 = 10000 + random.nextInt(90000);

        String text = "abc " + number1 +
                " !!!@@@ " + number2 +
                " ####$$$$%%%% " +
                "HELLO " + number3 +
                " 12345 !!!!!!";

        System.out.println("Initial text:");
        System.out.println(text);

        Pattern pattern = Pattern.compile("[^A-Za-zА-Яа-яІіЇїЄє]+");
        Matcher matcher = pattern.matcher(text);

        String longest = "";

        while (matcher.find()) {

            String current = matcher.group().trim();

            if (current.length() > longest.length()) {
                longest = current;
            }
        }

        System.out.println("\nFirst set of characters of maximum length without letters:");
        System.out.println(longest);
    }
}