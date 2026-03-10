import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class KeyLoggerDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            FileWriter writer = new FileWriter("keystrokes.txt", true);

            System.out.println("Simple Key Logger Demo");
            System.out.println("Type something (type 'exit' to stop):");

            while (true) {
                String input = scanner.nextLine();

                if (input.equalsIgnoreCase("exit")) {
                    break;
                }

                writer.write(input + "\n");
                writer.flush();

                System.out.println("Logged: " + input);
            }

            writer.close();
            scanner.close();

            System.out.println("Keystrokes saved to keystrokes.txt");

        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }
}