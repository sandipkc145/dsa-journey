
public class CharacterFrequency {
    public static void main(String[] args) {

        String sentence1 = "banana";

        // Convert String into character array
        char[] letter = sentence1.toCharArray();

        // Create frequency array for 26 alphabets
        int[] frequency = new int[26];

        // Count character occurrences
        for (int i = 0; i < letter.length; i++) {

            int index = letter[i] - 'a';

            frequency[index]++;
        }

        // Print character frequencies
        for (int i = 0; i < 26; i++) {

            if (frequency[i] > 0) {

                char ch = (char) (i + 'a');

                System.out.println(ch + " = " + frequency[i]);
            }
        }
    }
}
