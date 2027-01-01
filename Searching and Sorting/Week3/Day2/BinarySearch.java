public class BinarySearch {

    public static int binarySearch(int[] arr, int target) {
       int start=0;
       int end = arr.length-1;
       while (start<=end) {{
        int mid = (start+end)/2;
        if(target == arr[mid]){
            return mid;

        } else if(target>=arr[mid]){
            start=++mid;


            
        }else{
            end=--mid;
        }

        }
       }
        
       
       return -1;
    }

    public static void main(String[] args) {

        int[] arr = {2, 5, 8, 12, 16, 23, 38, 45};
        int target = 45;

        int result = binarySearch(arr, target);

        System.out.println("Target found at index: " + result);
    }
}