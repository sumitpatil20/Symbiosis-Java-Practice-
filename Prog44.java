//30.Print reverse string in java Program
public class Prog44{
    public static void main(String[] args) {
        String originalString = "hello";
        StringBuilder sb = new StringBuilder(originalString);
        String reversedString = sb.reverse().toString();
        System.out.println("Original: " + originalString);
        System.out.println("Reversed: " + reversedString);
    }
}
