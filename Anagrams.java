import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Anagrams {
    public static  List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) {
            return result;
        }

        int freqOfp[] = new int[26];
        int windowFreq[] = new int[26];
        for (int i = 0; i < p.length(); i++) {
            freqOfp[p.charAt(i) - 'a']++;
        }
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            windowFreq[s.charAt(right) - 'a']++;
            if (right - left + 1 > p.length()) {
                windowFreq[s.charAt(left) - 'a']--;
                left++;
            }
            if (right - left + 1 == p.length()) {
                if (Arrays.equals(freqOfp, windowFreq)){
                result.add(left);
            }}
        }
        return result;
    }

    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";
     List<Integer> res= findAnagrams(s, p);
     System.out.println(res); 
      
}}