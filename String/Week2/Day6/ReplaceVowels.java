
import java.util.Scanner;

public class ReplaceVowels {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String word = scanner.nextLine();
        word= word.replaceAll("[aeiouAEIOU]", "*");
        // word = word.replaceAll("(?i)[aeiou]", "*");//for case sensative also works
        System.out.println(word);
        
        


        scanner.close();
    }
}
