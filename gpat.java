public class gpat {
    public static void main(String[] args) {
        for (int i = 1; i <= 7; i++) {  // 7 rows for height
            for (int j = 1; j <= 7; j++) {  // 7 columns for width
                if (j == 1 ||                        // Left vertical line
                    (i == 1 && j < 7) ||             // Top line
                    (i == 7 && j < 7) ||             // Bottom line
                    (j == 7 && i > 3) ||             // Right vertical line (for bottom part)
                    (i == 4 && j > 3 && j < 7)) {   // Middle horizontal line for G's inner part
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Move to the next line
        }
    }
}
