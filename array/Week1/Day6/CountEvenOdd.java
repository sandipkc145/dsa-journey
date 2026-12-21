public class CountEvenOdd{
    public static void countEvenOdd(int[] arr,int oddCounter, int evenCounter) {
       if(arr==null || arr.length==0){

        System.out.println("sorry your array is not eligible for this program.");

       }else{

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                evenCounter++;
            }else{
                oddCounter++;
            }
            
        }
        System.out.println("odd: "+ oddCounter+" even: "+evenCounter);

       }

        
        
    }
    public static void main(String[] args) {
        int[]arr= {1,2,3,4,5,6,0,100};
        int oddCounter=0;
        int evenCounter=0;
        countEvenOdd(arr,oddCounter,evenCounter);
        
        
    }
}