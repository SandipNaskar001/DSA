package fundamentals;

public class WildcardMatch {

    public boolean wildcheck(String s, String p) {
        // when finishes
        if (s.length() == 0 && p.length() == 0) {
            return true;
        }
        if (p.length() == 0) {
            return false;
        }
        if (p.charAt(0) == '*') {
            // empty * logic
            boolean nothing = wildcheck(s, p.substring(1));
            // 1.false, 2.false
            boolean oneChar = false;
            if (s.length() > 0) {
                oneChar = wildcheck(s.substring(1), p);
                // 1
            }
            return nothing || oneChar;
        }
        if (s.length() == 0) {
            return false;
        }
        if (p.charAt(0) == '?' || p.charAt(0) == s.charAt(0)) {
            return wildcheck(s.substring(1), p.substring(1));
            // 1 1
        }
        return false;
    }

    public static void main(String[] args) {

        WildcardMatch wm = new WildcardMatch();
        System.out.println(wm.wildcheck("hello", "he???o"));
        System.out.println(wm.wildcheck("hero", "he?o"));
        System.out.println(wm.wildcheck("heyo", "h*?o"));

    }
}