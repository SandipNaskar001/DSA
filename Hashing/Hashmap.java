import java.util.HashMap;
import java.util.Map;
public class Hashmap {
    public static void main(String[] args) {

        HashMap <String,Integer> map= new HashMap<>();

        map.put("India",100);
        map.put("US",200);
        map.put("China",250);
        map.put("Japan",104);


        System.out.println(map);

        if(map.containsKey("China")){
            System.out.println("present");
        }else{
            System.out.println("not present");
        }
        System.out.println(map.get("Japan"));
        for( Map.Entry <String ,Integer> e:map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
    }
}
