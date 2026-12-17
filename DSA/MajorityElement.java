import java.util.*;
public class MajorityElement {
    public static int MajorityElement(int[] nums){
        int n = nums.length;
        int candidate = 0;
        int count = 0;
        for(int i=0;i<n;i++){
            if(count == 0){
                candidate = nums[i];
            }
            if(nums[i] == candidate){
                count++;
            }else{
                count--;
            }
        }
        return candidate;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Majority "+ MajorityElement(arr));
    }
}
