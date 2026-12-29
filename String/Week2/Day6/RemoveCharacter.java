
import java.util.Scanner;

public class RemoveCharacter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String word = scanner.nextLine();

        System.out.print("Enter a character to remove: ");
        char target = scanner.next().charAt(0);
        // this helps to achieve the bnn when banana is enter and a is wiped out
        word=word.replace(String.valueOf(target),""); 
        
        System.out.println(word);


        


        scanner.close();
    }
}
