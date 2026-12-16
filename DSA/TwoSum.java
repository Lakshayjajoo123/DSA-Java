// Example 1:
// Input: nums = [2,7,11,15], target = 9
// Output: [0,1]
// Example 2:
// Input: nums = [3,2,4], target = 6
// Output: [1,2]
// Example 3:
// Input: nums = [3,3], target = 6
// Output: [0,1]
import java.util.*;
class TwoSum{
    public static int[] TwoSum(int[] arr,int target){
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int a = target - arr[i];
            if (map.containsKey(a)) {
                return new int[]{map.get(a), i};
            }
            map.put(arr[i], i);
        }
        return new int[0];
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter n elements of arrays: ");
        int[] arr= new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Target: ");
        int target = sc.nextInt();
        System.out.println(Arrays.toString(TwoSum(arr,target)));
    }
}
