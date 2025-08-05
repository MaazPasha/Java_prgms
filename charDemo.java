import java.util.*;

public class charDemo {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter 10 uppercase alphabets: ");
        char[] ch = new char[10];
        
        for (int i = 0; i < ch.length; i++) {
            
            ch[i] = s.next().charAt(0); // Get first character only

            if (!Character.isUpperCase(ch[i])) {
                System.out.println("Wrong input");
                break;
            } else {
                ch[i] = Character.toLowerCase(ch[i]); // Convert to lowercase
            }
        }

        System.out.println("Lower case with ASCII values:");
        for (char c : ch) {
            if (c == '\u0000') continue; // Skip uninitialized characters
            System.out.println(c + " -> " + (int) c); // Show char and ASCII
        }

        s.close();
    }
}
