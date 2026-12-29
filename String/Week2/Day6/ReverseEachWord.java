
import java.util.Scanner;

public class ReverseEachWord {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();
        String[]words= sentence.split(" ");
        StringBuilder result = new StringBuilder();
        for(String word: words){
            StringBuilder reversedReadyWord = new StringBuilder(word);
            result.append(reversedReadyWord.reverse().append(" "));


        }

       System.out.println(result.toString().trim());


        scanner.close();
    }
}
