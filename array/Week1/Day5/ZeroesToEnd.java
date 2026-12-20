//move all zeros to the end while maintaining the original order of the non-zero elements.
public class ZeroesToEnd {
    public static void zeroToEnd(int[] arr) {
       int j = 0;
       

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[j];
                arr[j]= arr[i];
                arr[i]=temp;
                
                j++;
             
            }

            

           
        }

       
        System.out.println(java.util.Arrays.toString(arr));
        
    }
    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12};
        zeroToEnd(arr);
        
    }
    
}
