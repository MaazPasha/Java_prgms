
public class maxsubarray {
    public static void maxsubarray(int arr[]){
        int maxsum=Integer.MIN_VALUE;
        int tp=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int cursum=0;
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                    cursum+=arr[k];
                }
                tp++;
                System.out.println();
                System.out.println("cursum is:"+ cursum);
                if(maxsum<cursum){
                    maxsum=cursum;
                }
            }
            
        }
        System.out.println("maxsum is:" + maxsum);
        System.out.println(tp);
    }
    public static void maxx(int a[]){
        int ms=Integer.MIN_VALUE;
        int cs=0;
        // int smallest=Integer.MAX_VALUE;
        // for(int i=0;i<a.length;i++){
        //     if(smallest<a[i]){
        //         smallest=a[i];
        //     }
        // }
        for(int i=0;i<a.length;i++){
            cs+=a[i];
            cs=Math.max(cs,a[i]);
            ms=Math.max(cs,ms);
        }
        System.out.println(ms);
    }
    public static void pre(int a[]){
        int ms=Integer.MIN_VALUE;
        int cs=0;
        int prefix[]= new int[a.length];
        prefix[0]=a[0];
        for(int i=1;i<a.length;i++){
            prefix[i]=prefix[i-1]+a[i];
        }
        for(int i=1;i<a.length;i++){
            for(int j=i;j<a.length;j++){
                cs+=a[i];
            
            cs=i==0?prefix[j]:prefix[j]-prefix[i-1];
        
        if(ms<cs){
          ms=cs;
        }
    }
    }
    System.out.println(ms);

    }
    public static void main(String[] args) {
        int arr[]={-2,-3,-1,-2,-3};
        maxsubarray(arr);
        
    }
}
