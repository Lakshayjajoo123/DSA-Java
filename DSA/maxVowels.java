import java.util.*;

public class maxVowels {
    public static int maxVowels(String s,int k){
        int left = 0;
        int count=0;
        int maxCount = 0;
        for(int right=0;right<s.length();right++){
            if(s.charAt(right) == 'a' || s.charAt(right) == 'e' || s.charAt(right) == 'i' || s.charAt(right) == 'o' ||s.charAt(right) == 'u' ){
                count++;
            }
            if(right-left+1==k){
                maxCount = Math.max(maxCount,count);
                if(s.charAt(left) == 'a' || s.charAt(left) == 'e' || s.charAt(left) == 'i' ||s.charAt(left) == 'o' ||s.charAt(left) == 'u' ){
                count--;
                }
                left++;
            }
        }
        return maxCount;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String s = sc.next();
        int k = sc.nextInt();
        System.out.println(maxVowels(s, k));
    }
}
