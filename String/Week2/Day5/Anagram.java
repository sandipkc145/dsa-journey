import java.util.Arrays;
//instead of using the array.sort(firstone) i tried my algorrith to test, it runs on ascii value
public class Anagram{
    public static void main(String[] args) {
        String one = "care";
        String two = "Race";
        char[] firstOne = one.toLowerCase().toCharArray();
        char[] secondTwo = two.toLowerCase().toCharArray();
        for(int i = 0; i<firstOne.length-1; i++){
            for(int j = i+1; j<firstOne.length;j++){
                if (firstOne[i]>firstOne[j]){
                char temp = firstOne[i];
                    firstOne[i]= firstOne[j];
                    firstOne[j]=temp;

                }
            }

        }
        for(int i = 0; i<secondTwo.length-1; i++){
            for(int j = i+1; j<secondTwo.length;j++){
                if (secondTwo[i]>secondTwo[j]){
                char temp = secondTwo[i];
                    secondTwo[i]= secondTwo[j];
                    secondTwo[j]=temp;

                }
            }

        }
        System.out.println(Arrays.toString(firstOne)+ " "+Arrays.toString(secondTwo));

        
        if(Arrays.equals(firstOne, secondTwo)){
            System.out.println("Anagram");
        }else{
            System.out.println("not anagram");
        }

    }
}