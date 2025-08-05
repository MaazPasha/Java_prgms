public class Bpat {
    public static void main(String[] args) {
        
        // Loop through 7 rows
        for (int i = 1; i <= 7; i++) {
            // Loop through 4 columns
            for (int j = 1; j <= 4; j++) {
                
                // Conditions:
                // Left vertical line: j == 1
                // Right vertical line only on upper and lower curves (i != 4)
                // Horizontal lines: top (i == 1), middle (i == 4), bottom (i == 7)
                if (j == 1 || 
                    (j == 4 && i != 4) || 
                    (i == 1 && j <= 4) || 
                    (i == 4 && j <= 4) || 
                    (i == 7 && j <= 4)) {
                    
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Move to next line
        }
    }
}
