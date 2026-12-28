import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.TreeSet;

public class unionArray {
    public static ArrayList<Integer> unionArray(int[] nums1,int[] nums2){
        //Brute Force
        // TreeSet<Integer> set = new TreeSet<>();
        // for(int num : nums1){
        //     set.add(num);
        // }
        // for(int num : nums2){
        //     set.add(num);
        // }
        // int[] result = new int[set.size()];
        // int i = 0;
        // for (int num : set) {
        //     result[i++] = num;
        // }
        // return result;

        //Optimal Approach -> Two Pointer
        int i=0; // Array 1
        int j=0; // Array 2
        ArrayList<Integer> list = new ArrayList<>();
        int n = nums1.length;
        int m = nums2.length;
        while(i<n && j<m){
            if(nums1[i] < nums2[j]){
                if (list.isEmpty() || list.get(list.size() - 1) != nums1[i]) {
                    list.add(nums1[i]);
                }
                i++;
            }            
            else if(nums1[i] > nums2[j]){
                if (list.isEmpty() || list.get(list.size() - 1) != nums2[j]) {
                    list.add(nums2[j]);
                }
                j++;
            }
            else{
                if (list.isEmpty() || list.get(list.size() - 1) != nums1[i]) {
                    list.add(nums1[i]);
                }
                i++;
                j++;
            }
        }
        while(i<n){
            if (list.isEmpty() || list.get(list.size() - 1) != nums1[i]) {
                    list.add(nums1[i]);
                }
            i++;
        }
        while(j<m){
            if (list.isEmpty() || list.get(list.size() - 1) != nums2[j]) {
                list.add(nums2[j]);
            }
            j++;
        }
        return list;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Array 1: ");
        int n = sc.nextInt();
        int[] arr1 = new int[n];
        for(int i=0;i<n;i++){
            arr1[i] = sc.nextInt();
        } 
        System.out.println("Array 2: ");
        int n1 = sc.nextInt();
        int[] arr2 = new int[n1];
        for(int i=0;i<n1;i++){
            arr2[i] = sc.nextInt();
        }
        ArrayList<Integer> list = unionArray(arr1, arr2);
        System.out.println("Unique Array and Sorted array: " +  list);
    }
}
