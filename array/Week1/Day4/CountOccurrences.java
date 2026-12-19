//count the target value is occurred to seen how many times
public class CountOccurrences {
    public static void counter(int[] arr) {
        int target = 2;
        int count=0;
        for(int elem: arr){
            if(target==elem){
                count+=1;

            }
        }
        System.out.println("the occurrence of targeted number is : "+ count);
        
    }
    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 2, 9, 2, 4};
        counter(arr);


    }    
}
