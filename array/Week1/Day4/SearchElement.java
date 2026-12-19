//find the element 
public class SearchElement{

    public static void Search(int[] arr) {
     
        int target = 30;
        boolean found = false;
        for(int elem: arr){
            if(elem==target){
                found=true;
                break;

               
            }
        }
        System.out.println("Target element is found in the array: "+ found);
    
    }
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        Search(arr);

        
    }
}