import java.util.Scanner;

public class LexicographicalComparison {

    public static void compareStrings(String first, String second) {

            System.out.println(first.compareTo(second));// subtract the first length by second 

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