package fundamentals;

public class AnargramCheck {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        int count[] = new int[26];
       
        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }
        for (char ch : t.toCharArray()) {
            count[ch - 'a']--;
        }
        for (int val : count) {
            if (val != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s = "bat";
        String t = "abt";

        AnargramCheck aCheck = new AnargramCheck();
        boolean res = aCheck.isAnagram(s, t);
        System.out.println(res);
    }
}
