import java.util.*;
public class Chaar {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        char ch = s.next().charAt(0);
        
            for(int i=0;i<26;i++){
                if(ch=='A'+i){
                    ch=Character.toLowerCase(ch);
                    break;
            }else{
                ch  = Character.toUpperCase(ch);
                break;
            }
        
    }
    System.out.println("welcome "+ ch);

}
}
