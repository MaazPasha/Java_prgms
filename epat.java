public class epat {
    public static void main(String[] args) {
        for (int i = 1; i <= 7; i++) {  // 7 rows for height
            for (int j = 1; j <= 5; j++) {  // width of E
                if (j == 1 ||                      // Left vertical line
                    i == 1 ||                     // Top line
                    i == 4 ||                     // Middle line
                    i == 7)                       // Bottom line
                {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Next line
        }
    }
}
