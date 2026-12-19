//better approached solution for the Firstandlastoccurrences
public class firstandLastOccurrenceFinder2{
    public static void findFirstAndLast(int[] arr, int target) {
        int firstIndex = -1;
        int lastIndex = -1;

        for(int i=0;i<arr.length;i++){
            if (target==arr[i] && firstIndex<0){
                firstIndex=i;
            } else if(target==arr[i]){
                lastIndex=i;
            }
        }

        if(lastIndex==-1){
            lastIndex=firstIndex;
        }

        System.out.println("First Index: " + firstIndex);
        System.out.println("Last Index: " + lastIndex);
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 2, 9, 2, 4};
        int target = 2;

        findFirstAndLast(arr, target);
    }
}