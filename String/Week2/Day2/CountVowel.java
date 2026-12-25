public class CountVowel {
    public static void main(String[] args) {
        String welcome= "hi this is me sandip kc and namaste to you all";

        int count = 0;
        for (int i = 0; i < welcome.length(); i++) {
            char ch = welcome.toLowerCase().charAt(i);
            if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'|| ch=='u'){
            

                count+=1;

            }
            
        }
        System.err.println("the total number of vowel letter is : "+count);
    }
    
}
