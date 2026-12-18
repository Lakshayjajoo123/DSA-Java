import java.util.Arrays;
import java.util.Scanner;

public class productExceptSelf {
    public static int[] productExceptSelf(int[] nums){
        int n = nums.length;
        int[] prefix = new int[n];
        // int[] suffix = new int[n];
        // int[] result = new int[n];
        prefix[0] = 1;
        int suffix = 1;
        // suffix[n-1] = 1;
        for(int i=1;i<n;i++){
            prefix[i] = prefix[i-1] * nums[i-1];
        }
        // for(int i=n-2;i>=0;i++){
        //     suffix[i] = suffix[i+1] * nums[i+1];
        // }
        for(int i=n-1;i>=0;i--){
            prefix[i] = prefix[i] * suffix;
            suffix = suffix * nums[i];
        }
        return prefix;
    }
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums =  new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(productExceptSelf(nums)));
    }
}
