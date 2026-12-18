import java.util.HashMap;
import java.util.Scanner;

public class subarraySum {
    public static int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum = 0;
        int count = 0;
        map.put(0,1);
        for(int num : nums){
            sum += num;
            count += map.getOrDefault(sum-k, 0);
            map.put(sum,map.getOrDefault(sum,0) + 1);
        }
        return count;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements in Array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("target : ");
        int target = sc.nextInt();
        int a = subarraySum(arr,target);
        System.out.println(a);
    }
}
