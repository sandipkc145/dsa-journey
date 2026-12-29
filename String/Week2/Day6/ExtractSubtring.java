
import java.util.Scanner;

public class ExtractSubtring{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Take string input
        System.out.print("Enter a string: ");
        String word = scanner.nextLine();

       String sub= word.substring(3,5);
       System.out.println(sub);



        scanner.close();
    }
}
