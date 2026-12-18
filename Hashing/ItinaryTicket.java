import java.util.HashMap;

public class ItinaryTicket {

    public static String getStart(HashMap<String, String> ticket) {
        HashMap<String, String> revMap = new HashMap<>();
        for (String k : ticket.keySet()) {
            revMap.put(ticket.get(k), k);

        }
        for (String key : ticket.keySet()) {
            if (ticket.containsKey(key) != revMap.containsKey(key)) {
                return key;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        HashMap<String, String> tickets = new HashMap<>();

        tickets.put("Chennai", "Bengaluru");
        tickets.put("Mumbai", "Delhi");
        tickets.put("Kolkata", "Chennai");
        tickets.put("Delhi", "Kolkata");

        String start = getStart(tickets);

        while (tickets.containsKey(start)) {
            System.out.print(start + "->");
            start = tickets.get(start);
        }
        System.out.println(start);
    }

}
