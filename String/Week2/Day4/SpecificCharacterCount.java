
import java.util.Scanner;

public class SpecificCharacterCount {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String sentence = scanner.nextLine();

        System.out.print("Enter a character: ");
        char target = scanner.next().charAt(0);

        int count = 0;

        // Count the target character
        for (int i = 0; i < sentence.length(); i++) {

            if (sentence.charAt(i) == target) {
                count++;
            }
        }

        System.out.println("Character '" + target + "' appears " + count + " times.");

        scanner.close();
    }
}
