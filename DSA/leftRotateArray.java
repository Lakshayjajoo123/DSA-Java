import java.util.Arrays;
import java.util.Scanner;

public class leftRotateArray {
    public static int[] leftRotateArray(int[] nums){
        int temp = nums[0];
        for(int i = 1; i < nums.length; i++){
            nums[i-1] = nums[i];
        }
        nums[nums.length-1] = temp;
        return nums;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("left Rotated Array by one: " + Arrays.toString(leftRotateArray(arr)));
    }
}

