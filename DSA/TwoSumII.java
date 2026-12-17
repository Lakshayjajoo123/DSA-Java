import java.util.*;
public class TwoSumII {
    public static int[] TwoSumII(int[] nums,int target){
        int l = 0;
        int r = nums.length - 1;
        while(l<=r){
            if(nums[l] + nums[r] > target){
                r--;
            }
            if(nums[l] + nums[r] < target){
                l++;
            }
            if(nums[l] + nums[r] == target){
                return new int[]{l+1,r+1};
            }
        }
        return new int[]{};
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr =new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int target =sc.nextInt();
        System.out.println(Arrays.toString(TwoSumII(arr,target)));
    }
}
