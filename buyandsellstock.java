import java.util.*;
public class buyandsellstock {
    public static int profit(int[] prices){
        int buyprice=Integer.MAX_VALUE;
        int maxprofit=0;
        for(int i=0;i<prices.length;i++){
            if(buyprice<prices[i]){
                int profit=prices[i]-buyprice;
                maxprofit=Math.max(profit,maxprofit);
            }else{
                buyprice=prices[i];
            }

        }
        return maxprofit;
    }
    public static void main(String[] args) {
        int[] prices=new int[6];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<prices.length;i++){
            prices[i]=sc.nextInt();
        }
        System.out.println(profit(prices));
    }
    
}
