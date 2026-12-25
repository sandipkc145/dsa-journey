public class CountConsonant {

     public static void main(String[] args) {
        String welcome= "hi this is me sandip kc and namaste to you all";
        //String noSpaces = welcome.replace(" ", ""); this can be also use

        int count = 0;
        for (int i = 0; i < welcome.length(); i++) {
            char ch = welcome.toLowerCase().charAt(i);
            if(ch!='a' && ch!='e' && ch!='i' && ch!='o' && ch!='u' && ch!=' '){ //we need to add spaces for as it will also be counted 
            

                count+=1;

            }
            
        }
        System.out.println("the total number of consonent letter is : "+count);
    }

    
}
