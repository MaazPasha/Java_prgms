import java.util.*;
public class DataTypes {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("enter upper case letters:");
        char c[]=new char[10];
        for(int i=0; i<c.length; i++){
            c[i]=s.next().charAt(0);
            char upper = c[i];
            if(!Character.isUpperCase(upper)){
                System.out.println("Wrong input");
                break;

            }
            else if(Character.isUpperCase(upper)){
                c[i]=Character.toLowerCase(upper);
            }
        }
        for(char a:c){
                System.out.println(a+" "+(int)a);
        }
        
    }
}
