//finding max and min from the array
public class LargestSmallest{

    public static void minAndMax(int[] arr){
        if (arr==null || arr.length ==0){
            System.out.println("array doesn't have any element");
            return;
        }

        int max= arr[0];
        int min= arr[0];

        for (int i=1;i<arr.length;i++){
            if (max<arr[i]){
                max=arr[i];
            }
            if (min>arr[i]){
                min=arr[i];
            }
        }

        System.out.println("max: "+max + " min: "+ min);
    }
    public static void main(String[] args) {
        int[] arr= {1,2,0,-1,-6,-2,5,6,0,0};
        minAndMax(arr);

        
    }
}