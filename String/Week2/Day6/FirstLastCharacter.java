
import java.util.Scanner;

public class FirstLastCharacter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String word = scanner.nextLine();

        char[] arr= word.toCharArray();
        System.out.println("First element : "+arr[0]);
        System.out.println("Last element : "+arr[arr.length-1]);


        scanner.close();
    }
}
