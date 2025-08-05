public class dpat {
    public static void main(String[] args) {
        for (int i = 1; i <= 7; i++) {  // 7 lines for height
            for (int j = 1; j <= 5; j++) {  // width of the letter
                if (j == 1 ||                     // Left vertical line
                    (i == 1 && j < 5) ||         // Top horizontal line
                    (i == 7 && j < 5) ||         // Bottom horizontal line
                    (j == 5 && i > 1 && i < 7))  // Right curve
                {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Move to next line
        }
    }
}
