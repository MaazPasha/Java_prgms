public class insertionsort {
    public static void sortt(int[] a){
        for(int i=1;i<a.length;i++){
            int cur=a[i];
            int prev=i-1;  //you can treat prev as 'j' also
            while(prev>=0 && a[prev]>cur){
                a[prev+1]=a[prev];
                prev--;
            }
            a[prev+1]=cur;
        }
    }
    public static void printt(int[] a){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int[] a={5,2,8,1,9};
        sortt(a);
        printt(a);
    }
}
