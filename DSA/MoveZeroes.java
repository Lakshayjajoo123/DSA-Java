import java.util.*;
public class MoveZeroes {
    public static int[] MoveZeroes(int[] nums){
        int j = 0;
        if(nums.length == 1){
            if(nums[0] == 0){
                return nums;
            }
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i] != 0){
                int temp =nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }  
        }
        return nums;
    }
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums =  new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(MoveZeroes(nums)));
    }
}
