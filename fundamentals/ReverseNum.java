package fundamentals;

public class ReverseNum {
    public static void main(String[] args) {
        int num=2002;
        int rev=0,rem;
        int checkRev=num;
        while (num>0) {
            rem=num%10;
            rev=rev*10+rem;
            num/=10;
        }
        if(rev==checkRev){
            System.out.println(true);
        }else{
            System.out.println(false);
        }

    }
}
