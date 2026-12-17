import java.util.*;

public class MaxAvgSubarray {
    public static double MaxAvgSubarray(int[] nums,int k){
        int l=0;
        double maxavg =  Double.NEGATIVE_INFINITY;
        int count = 0;
        int sum = 0;
        for(int r=0;r<nums.length;r++){
            sum += nums[r];
            if(r-l+1 == k){
                double avg = (double) sum/k;
                maxavg = Math.max(avg,maxavg);
                count--;
                sum = sum - nums[l];
                l++;
            }
        }
        return maxavg;
        }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Window Size: ");
        int k = sc.nextInt();
        System.out.println("Maximum Average"+ MaxAvgSubarray(arr,k));
    }
}
