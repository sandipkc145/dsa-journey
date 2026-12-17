//Sum and Average: Calculate and print the sum and average of all array elements.
public class SumAverage {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5};
        int sum= 0;
        for(int num: arr){
            sum=sum+num;
        }

       double avg= (double)sum/arr.length;

        System.out.println("Avg: "+ avg + " Sum: "+ sum);
    }
    
}
