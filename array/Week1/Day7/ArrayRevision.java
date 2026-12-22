import java.util.Scanner;

public class ArrayRevision{
    public static void sumAvg(int[] arr){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];

        }
        int avg= (int) sum/arr.length;
        System.out.println("sum: "+sum + " avg: " + avg);



        
    }

    public static void secondLargest(int[] arr) {
        int max1=arr[0];
        int max2= arr[1];
        if (max1<max2){
            max1=max2;
            max2=arr[0];
        }
        for (int i=2; i<arr.length;i++){
            if(max1<arr[i]){
                max2=max1;
                max1=arr[i];

            }else if(max2<arr[i]){
                max2=arr[i];

            }
        }

        System.out.println("max1: " +max1 + " max2: "+ max2);
        
    }

    public static void findElement(int[] arr,int target) {
        boolean taretIsFound=false;
        
        for(int i=0;i<arr.length;i++){
            if (arr[i]==target){
                taretIsFound=true;
                break;
            }

            
        }
        if(taretIsFound==true){
            System.out.println("Target found");
        } else{
            System.out.println("Target was not found");

        }
        
       
    }

    public static void minAndMax(int[] arr) {

        int max=arr[0];
        int min= arr[0];
        for(int i : arr){
            if (i> max){
                max=i;
            }

            if(i<min){
                min=i;
            }
        }
        System.out.println("min: "+min + " Max: "+ max);
        
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the array size: ");
        int n = scanner.nextInt();
        int[] arr=new int[n];
        System.err.println("Enter the value");
        for (int i=0; i<n;i++){
            arr[i]=scanner.nextInt();
        }
        
        System.out.println(java.util.Arrays.toString(arr));
        sumAvg(arr);
        minAndMax(arr);
        System.out.print("enter the target number: ");
        int target=scanner.nextInt();
        findElement(arr, target);
        scanner.close();
        secondLargest(arr);



    
        
    }


}