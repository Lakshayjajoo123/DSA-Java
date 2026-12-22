import java.util.Scanner;

public class SearchInRotatedSortedArray {

    public static int SearchInRotatedSortedArray(int[] nums,int target){
        int n = nums.length;
        int start = 0;
        int end = n-1;
        while(start<=end){
            int mid = start + (end - start)/2;
            if(nums[mid] == target){
                return mid;
            }
            else if(nums[start] <= nums[mid]){
                if(nums[start] <= target && nums[mid] > target){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }
            else if(nums[end] >= nums[mid]){
                if(nums[end] >= target && nums[mid] < target){
                    start = mid + 1;
                }else{
                    end = mid - 1;
                }
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter Rotated Sorted Array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Target : ");
        int target = sc.nextInt();
        int a = SearchInRotatedSortedArray(arr,target);
        System.out.println(a);
    }
}
