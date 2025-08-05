import java.util.*;
public class j {
    public static int ss(int a[]){
        Arrays.sort(a);
        int l=a[0];
        int s=-1;
        for(int i=0;i<a.length;i++){
            if(a[i]>l){
                s=l;
                l=a[i];
            }
            else if(l!=a[i] && a[i]>s){
                s=a[i];
            }
        }
        return s;
    }
    public static void main(String[] args) {
        int a[]={10,20,5,6};
       System.out.println(ss(a));
    }
}
