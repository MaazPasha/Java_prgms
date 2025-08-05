public class ipat {
    public static void main(String[] args) {
        for (int i = 1; i <= 7; i++) {  // 7 rows for height
            for (int j = 1; j <= 5; j++) {  // 5 columns for width
                if (j == 3 ||                     // Middle vertical line
                    i == 1 ||                     // Top horizontal line
                    i == 7) {                     // Bottom horizontal line
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();  // Move to the next line
        }
    }
}
