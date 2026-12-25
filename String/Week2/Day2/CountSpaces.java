public class CountSpaces {
      public static void main(String[] args) {
        String welcome= "hi this is me sandip kc and namaste to you all";

        int count = 0;
        for (int i = 0; i < welcome.length(); i++) {
            char ch = welcome.toLowerCase().charAt(i);
            if(ch==' '){
            
                count+=1;

            }
            
        }
        System.out.println("the total number of spaces letter is : "+count);
    }
    
}
