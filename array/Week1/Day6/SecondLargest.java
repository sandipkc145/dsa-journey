public class SecondLargest {
    public static void main(String[] args) {
        int[]arr= {1,2,3,4,5,6,0,100};
        secondLargest(arr);  
    }

    public static void secondLargest(int[] arr) {

        

        if(arr==null || arr.length==0){
        System.out.println("sorry your array is not eligible for this program.");

       }else{

        int max1=arr[0];
        int max2=arr[1];
        if(max1<max2){
            max1=arr[1];
            max2=arr[0];

            for(int i=2; i<arr.length;i++){
                if(arr[i]>max1){
                    max2=max1;
                    max1=arr[i];
                }else if(arr[i]>max2){
                    max2=arr[i];
                }
            }

            System.out.println("max1: "+ max1 +" max2: "+ max2);
        } 
            
        }
               
    }
    
}
