import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the String: ");
        String word = scanner.next();
        String lower= word.toLowerCase();
        String finalword="";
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
        scanner.close();

        
    }
    
}
