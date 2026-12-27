
public class RepeatedCharacters {
    public static void main(String[] args) {

        String sentence = "programming";

        char[] letter = sentence.toCharArray();
        int[] frequency = new int[26];

        // Count frequency
        for (int i = 0; i < letter.length; i++) {
            int index = letter[i] - 'a';
            frequency[index]++;
        }

        // Find repeated characters
        System.out.println("Repeated characters:");

        for (int i = 0; i < 26; i++) {
            if (frequency[i] > 1) {
                char ch = (char) (i + 'a');
                System.out.println(ch);
            }
        }
    }
}
