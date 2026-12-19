//find the index of its first occurrence and its last occurrence.
public class FirstAndLastOccurrence {

    public static void firstandLastOccurrenceFinder(int[] arr, int target) {
        int firstIndex=-1;
        int lastIndex=-1;
        for(int i=0;i<arr.length;i++){
            if(target==arr[i]){
                firstIndex= i;
                break;

            }
        }
        for(int i=arr.length-1;i>=0;i--){
            if(target==arr[i]){
                lastIndex= i;
                break;

            }
        }


        if(firstIndex==-1){
            System.out.println(" the element is not present");
        }else if(firstIndex==lastIndex){
            System.out.println(" frequency of the element is only 1");
        }
        
        else{
            System.out.println("lastIndex: "+ lastIndex + " firstIndex: "+firstIndex);
        }

        
    }
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 2, 9, 2, 4};
        int target = 2;
        firstandLastOccurrenceFinder(arr, target);

        
    }
}
