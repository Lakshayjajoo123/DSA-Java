
import java.util.Scanner;

public class removeDuplicates {
    public static int removeDuplicates(int[] nums) {
        int i = 0;
        if(nums.length == 0) {
            return 0;
        }
        for(int j=1;j<nums.length;j++){
            if(nums[j] != nums[i]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Duplicate Element : " + removeDuplicates(arr));
    }
}
