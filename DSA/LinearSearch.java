import java.util.Arrays;
import java.util.Scanner;

public class LinearSearch {
    public static int LinearSearch(int nums[], int target) {
		//Your code goes here
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i] == target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter Value you want to search: ");
        int k = sc.nextInt();
        System.out.println("Value index at:  " + LinearSearch(arr,k));
    }
}
