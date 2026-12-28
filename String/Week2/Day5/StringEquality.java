import java.util.Scanner;

public class StringEquality {

    public static void compareStrings(String first, String second) {

       if(first.equals(second)){
        System.out.println("equal");
       }else{
        System.out.println("not equal");
       }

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