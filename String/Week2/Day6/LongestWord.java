
import java.util.Scanner;

public class LongestWord {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();
        String[] words = sentence.split(" ");
        String result = new String();
        int l= 0;
        for(String word: words){
            char[] letter= word.toCharArray();
            if (l<letter.length){
                l=letter.length;
                result= new String(letter);
            }
        }
        

        System.out.println(result);


        scanner.close();
    }
}
