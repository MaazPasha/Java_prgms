public class Apatt {
    public static void main(String[] args) {
        // Top triangle (3 lines)
        for (int i = 1; i <= 5; i++) {
            for (int ok = 1; ok <= 5-i+1;ok++) {
                System.out.print(" ");
            }
            if(i==1){
                System.out.print("*");
            }else{

                System.out.print("*");
                for (int ik = 1; ik <= 2*i-3; ik++) {
                    System.out.print(" ");
            }
            System.out.print("*");
            }
            System.out.println();
        }

        // Middle horizontal line
        System.out.println("* * * * * *");

        // Bottom legs (3 lines)
        for (int i = 1; i <= 4; i++) {
            
            for (int j = 1; j <= 6; j++) {
                if(j==1 || j==6){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
} 