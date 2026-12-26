import java.util.Scanner;

public class PalindromeChecker {

    public static void stringBuildPalindrome(String args) {
        StringBuilder word = new StringBuilder(args);
        String copyWord = word.toString();
        String reversedword= word.reverse().toString();
        if(reversedword.equals(copyWord)){
            System.out.println("Stringbuilder: this is palindrome");
        }else{
            System.out.println("Stringbuilder: this is not a palindrome");
        }


        
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String word = scanner.next();
        String lower= word.toLowerCase();
        String finalword="";

        //without String builder
        for(int i=lower.length()-1;i>=0;i--){
            char temp=lower.charAt(i);
            finalword= finalword+temp;
        
           
        }
        System.out.println(lower);
        System.out.println(finalword);

        if(finalword.equals(lower)){
            System.out.println("this is a palindrome");
        }else{
            System.out.println("this is not a palindrome");
        }

        stringBuildPalindrome(lower);


        scanner.close();



        
    }
    
}
