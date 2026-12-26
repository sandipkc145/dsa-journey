import java.util.Scanner;

public class ReverseString{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String sentence= scanner.nextLine();
        StringBuilder changedSentence = new StringBuilder(sentence);

        System.out.println(changedSentence);
        System.out.println(changedSentence.reverse());
        scanner.close();


    }
}