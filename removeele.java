import java.security.DrbgParameters;
import java.util.Scanner;
public class removeele {
    public static void main(String args[]){
        int[] a={1,2,3,4,5};
        int[] a1=new int[a.length];
        Scanner s=new Scanner(System.in);
        int k=s.nextInt();
        for(int i =0 ;i<a.length;i++){
            if(a[i]!=k){
                a1[i]=a[i];
            }
        }
        for(int i=0;i<a1.length;i++){
            System.out.println("new array is:"+a1[i]);
        }
        }
}
