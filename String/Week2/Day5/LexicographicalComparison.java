import java.util.Scanner;

public class LexicographicalComparison {

    public static void compareStrings(String first, String second) {

            System.out.println(first.compareTo(second));// subtract the first length by second through ascii value 
                    /* It immediately finds that a comes before b.

                    Their Unicode values are:
                    - a = 97
                    - b = 98
                    So Java calculates:
                    \[
                    97 - 98 = -1
                    \]

                    That's why you get -1. */
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = scanner.nextLine();

        System.out.print("Enter second string: ");
        String second = scanner.nextLine();

        compareStrings(first, second);

        scanner.close();
    }
}