//Array Input: Take array elements as input from the user using Scanner.
import java.util.Scanner;

public class ArrayInput{
    
   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the size of the array n: " );
        int  num= scanner.nextInt();
        int[] arr= new int[num];
        System.out.println("Enter the numbers in to the array: ");
        for(int i =0; i<arr.length; i++){
            arr[i]= scanner.nextInt();
        }
        scanner.close();

        System.out.println(java.util.Arrays.toString(arr));

    }
}