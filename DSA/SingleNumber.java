import java.util.Arrays;
import java.util.Scanner;

public class SingleNumber {
    public static int SingleNumber(int[] nums){
        int XOR = 0;
        for(int i=0;i<nums.length;i++){
            XOR ^= nums[i];
        }
        return XOR;
    } 
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter n elements of arrays: ");
        int[] arr= new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(SingleNumber(arr));
    }
}

