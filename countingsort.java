public class countingsort {
    public static void sortt(int[] a){
        int large=Integer.MIN_VALUE;
        int[] countarray= new int[a.length];
        for(int i=0;i<a.length;i++){
            large=Math.max(large,a[i]);
    }
    for(int i=0;i<a.length;i++){
        countarray[a[i]]++;
    }
    for(int i=0,j=0;i<countarray.length;i++){
        while(countarray[i]>0){
            a[j]=i;
            j++;
            countarray[i]--;
        }
    }
}
    public static void printt(int[] a){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
    }
    System.out.println();
}
public static void main(String[] args) {
    int[] a = {1,3,2,4,1,0};
    sortt(a);
    printt(a);
}
    }
