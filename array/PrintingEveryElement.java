// Print Every Element:
// Declare int[] values = {5, 15, 25, 35, 45}; and print each element along with its index using a loop.

class Print{
    int [] values = {5,15,25,35,45};
    public void PrintAll(){

        for(int i = 0; i < values.length; i++){
            System.out.println("Index : "+ i + " value = "+ values[i] );
        }

    }

}

public class PrintingEveryElement {
    public static void main (String [] args){
        Print Print = new Print();
        Print.PrintAll();
    }

    
}
