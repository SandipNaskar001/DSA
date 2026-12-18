public class NumberP {
    
   public static void printNum(int num){
    if(num==6){
        return;
    }
    System.out.println(num);
    printNum(num+1);
   }
    public static void main(String[] args) {
        int n=1;
        printNum(n);
    }
}
// in recursion space complexity is height of call stack * memory in each callstack