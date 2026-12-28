import java.util.Arrays;
import java.util.Scanner;

public class leftRotateArrayByK {
    public static int[] leftRotateArrayByK(int[] nums,int k){
        int n = nums.length;

        if (n == 0) {
            return nums;
        }

        k = k % n;
        // Better approach 
        // int[] temp = new int[k];

        // Step 1: Store first K elements
        // for(int i = 0;i<k;i++){
        //     temp[i] = nums[i];
        // }
        // int i = 0;
        // Step 2: Shift remaining elements
        // for(i=0;i<n-k;i++){
        //     nums[i] = nums[i+k];
        // }

        // Step 3: Place temp elements at the end
        // for(int j=0;j<k;j++){
        //     nums[i] = temp[j];
        //     i++;
        // }

        // Optimal Approach
        // Step 1: Reverse first K elements
        reverse(nums,0,k-1);
        // Step 2: Reverse remaining N-K elements
        reverse(nums,k, n-1);
        // Step 3: Reverse entire array
        reverse(nums,0, n-1);
        return nums;
    }
    static void reverse(int[] nums, int start, int end) {
        while(start < end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter Value by which you what to rotate");
        int k = sc.nextInt();
        System.out.println("left Rotated Array by one: " + Arrays.toString(leftRotateArrayByK(arr,k)));
    }
}
