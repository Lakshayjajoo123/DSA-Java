import java.util.Scanner;

class printMaxSubArray{
    public static void printMaxSubArray(int[] nums){
        int currSum = 0,start=0,ansStart=0,ansEnd=0;
        int maxSum = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            int a = currSum + nums[i];
            int b = nums[i];
            if(b>a){
                start = i;
            }
            currSum=Math.max(a,b);
            if(currSum > maxSum){
                ansStart = start;
                ansEnd = i;
            }
            maxSum = Math.max(currSum,maxSum);
        }
        for(int i = ansStart;i<=ansEnd;i++){
            System.out.print(nums[i] + " ");
        }
    }
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0 ;i<n;i++){
            arr[i] = sc.nextInt();
        }
        printMaxSubArray(arr);
    }
}