import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Enter input file: ");
            String inputFile = scanner.nextLine();

            System.out.print("Enter output file: ");
            String outputFile = scanner.nextLine();

            System.out.print("Enter letters: ");
            String letters = scanner.nextLine().toUpperCase();

            BufferedReader reader =
                    new BufferedReader(new FileReader(inputFile));

            BufferedWriter writer =
                    new BufferedWriter(new FileWriter(outputFile));

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println("Read: " + line);

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\s+");

                if (parts.length < 3) {

                    System.out.println("Wrong format.");
                    continue;
                }

                String surname = parts[0];
                String phone = parts[2];

                char firstLetter =
                        Character.toUpperCase(surname.charAt(0));

                if (letters.indexOf(firstLetter) != -1) {

                    System.out.println(
                            "Added phone: " + phone);

                    writer.write(phone);
                    writer.newLine();
                }
            }

            reader.close();

            writer.close();

            System.out.println("Done.");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}