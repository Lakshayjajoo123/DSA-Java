import java.util.*;
public class ValidAnagram {
    public static boolean Anagram(String s,String t){
        //Approach1;
        // s = s.toLowerCase();
        // t = t.toLowerCase();
        // if (s.length() != t.length()) {
        //     return false;
        // }
        // char[] a = s.toCharArray();
        // char[] b = t.toCharArray();
        // Arrays.sort(a);
        // Arrays.sort(b);
        // return Arrays.equals(a, b);

        //--> Approach 2 
        s = s.toLowerCase();
        t = t.toLowerCase();
        if (s.length() != t.length()) {
            return false;
        }
        int[] freq = new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }
        for(int i=0;i<26;i++){
            if(freq[i] != 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        System.out.println(Anagram(s,t));
    }
}
