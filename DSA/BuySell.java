import java.util.*;
public class BuySell {
    public static int BuySell(int[] prices){
        int minprice = prices[0];
        int maxProfit = 0;
        for(int i = 1 ;i<prices.length;i++){
            int profit = prices[i] - minprice;
            maxProfit= Math.max(maxProfit,profit);
            if(minprice > prices[i]){
                minprice = prices[i];
            }
        }
        return maxProfit;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int a = BuySell(arr);
        System.out.println(a);
    }
}
