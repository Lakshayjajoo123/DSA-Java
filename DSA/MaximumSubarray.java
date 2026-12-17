import java.util.*;
public class MaximumSubarray {
    public static int MaximumSubarray(int[] nums){
        int n = nums.length;
        int currSum = nums[0];
        int maxSum = nums[0];
        for(int i = 1;i<n;i++){
           int a = currSum + nums[i];
           int b = nums[i];
           currSum = Math.max(a,b);
           maxSum = Math.max(maxSum,currSum); 
        }
        return maxSum;
    }
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.print(MaximumSubarray(arr));
    }
}
