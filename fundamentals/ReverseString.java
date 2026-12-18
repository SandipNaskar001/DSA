package fundamentals;

public class ReverseString {
    public static void main(String[] args) {
        String charc="java Programing";
        String rev="";
        for(int i=charc.length()-1;i>=0;i--){
            rev= rev+charc.charAt(i);
        }
        System.out.println(rev);

    }
}
