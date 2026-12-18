public class CountOddEven {

    public static  void count(int []arr){

        if (arr == null) {
            System.out.println("Array is null");
            return;
        }
        
        int countOdd=0;
        int countEven=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
               countEven=countEven+1;
            }
            else{
                countOdd+=1;
            }
        }

            System.out.println("total odd count: "+countOdd);
            System.out.println("total even count: "+countEven);

        
    }
    public static void main(String[] args) {
        int[]arr= {1,2,3,4,5,6,7,9,9};
        count(arr);

    
    }
    
}
