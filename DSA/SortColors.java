import java.util.*;
public class SortColors {
    public static void SortColors(int[] nums){
        int l=0;
        int r=nums.length-1;
        int c= 0;
        while(c<=r){
            if(nums[c] == 0){
                int temp = nums[l];
                nums[l] = nums[c];
                nums[c] = temp;
                c++;
                l++;
            }
            else if(nums[c] == 1){
                c++;
            }
            else{
                int temp = nums[r];
                nums[r] = nums[c];
                nums[c] = temp;
                r--;
            }
        }
        for(int i =0;i<nums.length;i++){
            System.out.print(nums[i] + " ");
        }
    }
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums =  new int[n];
        for(int i=0;i<n;i++){
            nums[i] = sc.nextInt();
        }
        SortColors(nums);
    }
}

