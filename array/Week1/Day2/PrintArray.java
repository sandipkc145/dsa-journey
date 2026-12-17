//Print Array: Print all elements of an array using a loop.

class ArrayPrinter{
    int[] arr = new int[]{3,4,5,5,7};
    public void printArr(){

        for(int eachMember: arr){
            System.out.print( eachMember+ " ");
        }
        

    }
}
public class PrintArray{
    public static void main(String[] args) {
        ArrayPrinter printArray= new ArrayPrinter();
        printArray.printArr();
        
    }
}