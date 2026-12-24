import java.util.*;
public class longestOnes {
    public static int longestOnes(int[] nums,int k){
        int left = 0;
        int zeroCount = 0;
        int maxLength = 0;
        for(int right=0;right<nums.length;right++){
            if(nums[right] == 0){
                zeroCount++;
            }
            while(zeroCount > k){
                if(nums[left] == 0){
                    zeroCount--;
                }
                left++;
            }
            if(zeroCount <= k){
                maxLength = Math.max(maxLength,right-left+1);
            }
        }
        return maxLength;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Array input(0 or 1) : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Number of Zero: ");
        int k = sc.nextInt();
        System.out.println(longestOnes(arr,k));
    }
}
