//print numbers from n to 1 using recursion
public class Numberw {
public static void printNum(int num){ 
    if(num==0){
        return;
    }
    System.out.println(num);
    printNum(num-1);
}
    public static void main(String[] args) {
        int n=5;
        printNum(n);
    }
}
