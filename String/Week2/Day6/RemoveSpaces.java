
import java.util.Scanner;

public class RemoveSpaces {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take string input
        System.out.print("Enter a sentence: ");
        String word = scanner.nextLine();

       word= word.replace(" ", "");
        System.out.println(word);


        scanner.close();
    }
}
// replace():
// Replaces all occurrences of a specified character or sequence of characters.
// Does NOT support Regular Expressions (Regex).

// replaceAll():
// Replaces all occurrences that match a specified Regular Expression (Regex) pattern.
// Useful for pattern-based replacements, such as removing digits or whitespace.