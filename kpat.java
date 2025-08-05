public class kpat {
    public static void main(String[] args) {
        for (int i = 1; i <= 7; i++) {  // 7 rows for height
            for (int j = 1; j <= 5; j++) {  // 5 columns for width
                if (j == 1 ||                     // Left vertical line
                    i + j == 8 && i <= 4 ||       // Upper diagonal line (top left to bottom right)
                    i - j == 4) {                 // Lower diagonal line (bottom left to top right)
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();  // Move to the next line
        }
    }
}
