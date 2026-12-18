import java.util.HashMap;

public class HashTwosum {
    public static void main(String[] args) {
        int arr[]= {5, 2, 11, 7, 15};
        int target=9;
     HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<arr.length;i++){
            int currArr=arr[i];
            int second=target-currArr;
            if(map.containsKey(second)){
                System.out.println(currArr +","+ second);
                System.out.println("index" + map.get(second)+","+ i);
                return;
            }
            map.put(currArr, i);
        }
    }
}
