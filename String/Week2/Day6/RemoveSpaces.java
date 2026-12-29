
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
