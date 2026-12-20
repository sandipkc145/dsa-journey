//RightRotation by 2
public class RotationArray {
    public static void rightRotation(int[] arr) {
        int lastTemp=arr[arr.length-1];
        int secondLastTemp= arr[arr.length-2];
        int k=2;
        for(int i= arr.length-1;i>=k;i--){
            arr[i]=arr[i-k];

          


        }

        arr[0]= lastTemp;
        arr[1]=secondLastTemp;
        System.out.println(java.util.Arrays.toString(arr));
        
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        rightRotation(arr);

        
    }
    
}
