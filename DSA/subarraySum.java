import java.util.HashMap;
import java.util.Scanner;

public class subarraySum {
    public static int subarraySum(int[] nums, int k) {
        HashMap<Long,Integer> map = new HashMap<>();
        long  prefixSum = 0L;
        int maxLength = 0;
        map.put(0L,-1);
        for(int i=0;i<nums.length;i++){
            prefixSum += nums[i];
            long remaining  = prefixSum - k;
            if(map.containsKey(remaining)){
                maxLength = Math.max(maxLength, i - map.get(remaining));
            }
            map.putIfAbsent(prefixSum,i);
        }
        return maxLength;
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
