import java.util.*;
public class binarysearch {
    public static int bs(int a[],int k){
        int start=0;
        int end=a.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(a[mid]==k){
                return mid;
            }
            if(a[mid]<k){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
            
        }
        return -1;
    }
    public static void maxsubarray(int arr[]){
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<=arr.length;i++){
            for(int j=i;j<=arr.length;j++){
                int cursum=0;
                for(int k=i;k<=j;k++){
                    cursum+=arr[i];
                }
                System.out.println(cursum);
                if(maxsum<cursum){
                    maxsum=cursum;
                }
            }
            System.out.println(maxsum);
        }
    }
    public static void main(String[] args) {
        int arr[]={1};
        int key=0;
        // System.out.println("key is at:"+bs(arr,key));
        Scanner sc = new Scanner(System.in);
        System.out.println(bs(arr, key));
        
    }
}
