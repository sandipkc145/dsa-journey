public class ReverseArray{
    public static void reverseArray(int[] arr) {
        
        int index=0;
    
        for(int i=arr.length-1;i>=(arr.length/2); i--){ // this gives half in int
            int tempLast= arr[i];
            int tempFirst=arr[index];
            arr[index]=tempLast;
            arr[i]=tempFirst;
           
            index++;
           


            
        }

        System.out.println("reversed array : "+ java.util.Arrays.toString(arr));

        
    }
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5};
      
        reverseArray(arr);
    }
}