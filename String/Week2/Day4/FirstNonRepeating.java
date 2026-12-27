
public class FirstNonRepeating {
    public static void main(String[] args) {

        String sentence = "programming";

        char[] letter = sentence.toCharArray();
        int[] frequency = new int[26];

        // Count frequency
        for (int i = 0; i < letter.length; i++) {
            int index = letter[i] - 'a';
            frequency[index]++;
        }

        // Find first non-repeating character
        for (int i = 0; i < letter.length; i++) {

            int index = letter[i] - 'a';

            if (frequency[index] == 1) {
                System.out.println("First non-repeating character: " + letter[i]);
                break;
            }
        }
    }
}
