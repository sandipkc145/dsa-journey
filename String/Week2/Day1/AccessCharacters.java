public class AccessCharacters {
    public static void main(String[] args) {
        String name = "Sandip KC";
        for (char element : name.toCharArray()) {
            System.out.print(element);

        }

        System.out.println("");

        for (int i = 0; i < name.length(); i++) {
            System.out.print(name.charAt(i));
        }

        
    }
}
