

import java.util.Scanner;

public class LargestElement{
    public static int LargestElement(int[] nums){
        int max = Integer.MIN_VALUE;
        for(int i = 0 ;i<nums.length;i++){
            max = Math.max(nums[i],max);
        }
        return max;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Largest Element : " + LargestElement(arr));
    }
}