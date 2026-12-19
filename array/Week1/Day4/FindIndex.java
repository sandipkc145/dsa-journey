//find the index of an element in the array
public class FindIndex {

    public static void findIndex(int[] arr) {
        int index=-1;
        int target = 36;
        for(int i= 0; i<arr.length; i++){
            if (target==arr[i]){
                index=i;
                break;
            }


        }
       
        if (index==-1){
            System.out.println("target element is not in the array");
        }else{
             System.out.println("the index of the target element is: "+ index);
        }
        
    }
    public static void main(String[] args) {
        int[] arr = {12, 25, 36, 48, 59};
        findIndex(arr);
       

        
    }
    
}
