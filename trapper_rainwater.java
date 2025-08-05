public class trapper_rainwater {
    public static int rainwater(int height[]){
        int n=height.length;
        int leftmax[]=new int[n];
        int rightmax[]=new int[n];
        int trappedwater=0;
        leftmax[0]=height[0];
        for(int i=1;i<n;i++){
            leftmax[i]=Math.max(height[i],leftmax[i-1]);
        }
        rightmax[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            rightmax[i]=Math.max(height[i],rightmax[i+1]);
        }
        for(int i=0;i<n;i++){
        int waterlevel=Math.min(leftmax[i],rightmax[i]);
        trappedwater += waterlevel-height[i];
        
        }
        return trappedwater;
    }

    // }
    public static int trapp(int[] h){
        int n=h.length;
        int r=n-1,l=0;
        int res=0;
        int lmax=h[l],rmax=h[r];
        while(l<r){
            if(lmax<rmax){
                l++;
                lmax=Math.max(h[l],lmax);
                res+=lmax-h[l];
            }
            else{
                r--;
                rmax=Math.max(h[r],rmax);
                res+=rmax-h[r];
            }
        }
        return res;

    }
    public static void main(String[] args) {
        int a[]={0,1,0,2,1,0,1,2,1,2,1};
        System.out.println(trapp(a));
    }
}
