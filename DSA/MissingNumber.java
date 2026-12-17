import java.util.*;
public class MissingNumber {
    public static int MissingNumber(int[] nums){
        int n = nums.length;
        int sum = n*(n+1)/2;
        int exsum = 0;
        for(int i=0;i<n;i++){
            exsum += nums[i]; 
        }
        return sum - exsum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums =  new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        System.out.println("Missing : " + MissingNumber(nums));
    }
}
