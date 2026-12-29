import java.util.*;
public class MissingNumber {
    public static int MissingNumber(int[] nums){
        // Brute Force
        int n = nums.length;
        // for(int i=0;i<=n;i++){
        //     boolean found = false;
        //     for(int j=0;j<n;j++){
        //         if(i == nums[j]){
        //             found = true;
        //             break;
        //         }
        //     }
        //     if(found == false){
        //         return i;
        //     }
        // }
        // return -1;
        
        //Better Approach 
        // int n = nums.length;
        // int[] hash = new int[n+1];
        // for(int i = 0;i<n;i++){
        //     hash[nums[i]] = 1; 
        // }
        // for(int i=0;i<n+1;i++){
        //     if(hash[i] == 0){
        //         return i;
        //     }
        // }
        // return -1;

        // Mathematical Approach
        // long expectedSum = (long) n * (n+1)/2;
        // long actualSum = 0;
        // for(int i=0;i<n;i++){
        //     actualSum += nums[i];
        // }
        // return (int) (expectedSum - actualSum); 
    

        //XOR Approach
        int XOR1 = 0;
        int XOR2 = 0;
        for(int i=0;i<=n;i++){
            XOR1 ^= i;
        }
        for(int i=0;i<n;i++){
            XOR2 ^= nums[i];
        }
        return XOR1 ^ XOR2;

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
