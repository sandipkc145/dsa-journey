public class MoveZeros {
     public static void main(String[] args) {
        int[]arr= {1,2,3,0,5,6,0,100};
        movezero(arr);  
    }

    public static void movezero (int[] arr) {
        int j=0;

        if(arr==null || arr.length==0){
        System.out.println("sorry your array is not eligible for this program.");

       }else{

            for(int i=0; i<arr.length;i++){
                if(arr[i]!= 0){
                    int temp = arr[j];
                    arr[j]=arr[i];
                    arr[i]=temp;
                    j++;
                    
                   
                     System.out.println("max1: "+ java.util.Arrays.toString(arr));
                   
                }

            } 
            System.out.println("max1: "+ java.util.Arrays.toString(arr));
            
        }
               
    }
    


    
}
