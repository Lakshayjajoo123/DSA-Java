
import java.util.Scanner;

public class isSorted {
    public static boolean isSorted(int[] nums) {
        for(int i=1;i<nums.length;i++){
            if(nums[i] < nums[i-1]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Is Array Sorted : " + isSorted(arr));
    }
}
