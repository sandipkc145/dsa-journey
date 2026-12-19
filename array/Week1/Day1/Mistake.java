
// Spot the Mistake:
// Given int[] scores = {70, 80, 90};, what happens if you access scores[3], and how should you update the last element instead?

public class Mistake {
    static int[] scores = {70,80,90};

    public static void main(String[] args) {
      
        // System.out.println(scores[3]); this thing will give ArrayIndexOutOfBoundsException
        scores[scores.length-1]= 95;
        System.out.println(scores[scores.length-1]); // can be solved like this
        System.out.println(java.util.Arrays.toString(scores)); //this will give whole array in string
        
    }
    
}
