
import java.util.Scanner;

public class RemoveDuplicates {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String word = scanner.nextLine();

        StringBuilder result = new StringBuilder();

        char[] letters = word.toCharArray();

        for (int i = 0; i < letters.length; i++) {

            boolean found = false;

            for (int j = 0; j < result.length(); j++) {

                if (letters[i] == result.charAt(j)) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                result.append(letters[i]);
            }
        }

        System.out.println(result);

        scanner.close();
    }
}
