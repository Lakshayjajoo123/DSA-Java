import java.util.*;
public class MergeSortedArray {
    public static void MergeSortedArray(int[] nums1,int m,int[] nums2,int n){
        int i = m - 1;
        int j = n-1;
        int k = m+n-1;
        while(i>=0 && j>=0){
            if(nums1[i] > nums2[j]){
                nums1[k] = nums1[i];
                i--;
            }
            else{
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
        while(j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
        for(int a=0;a<m+n;a++){
            System.out.print(nums1[a] + " ");
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[] arr1 = new int[m + n];
        for(int i=0;i<m;i++){
            arr1[i] = sc.nextInt();
        }
        int[] arr2 = new int[n];
        for(int i=0;i<n;i++){
            arr2[i] = sc.nextInt();
        }
        MergeSortedArray(arr1,m,arr2,n);
    }
}
