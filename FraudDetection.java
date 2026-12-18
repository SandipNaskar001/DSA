import java.util.*;

class Transaction {
    String sender, receiver;
    int amount, time;

    Transaction(String s, String r, int a, int t) {
        sender = s;
        receiver = r;
        amount = a;
        time = t;
    }
}

public class FraudDetection {
    public static void main(String[] args) {
        Transaction[] t = {
            new Transaction("A", "B", 1000, 100),
            new Transaction("A", "B", 1000, 150),
            new Transaction("A", "C", 2000, 200),
            new Transaction("A", "B", 1000, 170)
        };

        int n = t.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                if (t[i].sender.equals(t[j].sender) &&
                    t[i].receiver.equals(t[j].receiver) &&
                    t[i].amount == t[j].amount &&
                    Math.abs(t[i].time - t[j].time) <= 60) {

                    System.out.println("Fraud Transactions:");
                    System.out.println(t[i].sender + " " + t[i].receiver + " " + t[i].amount + " " + t[i].time);
                    System.out.println(t[j].sender + " " + t[j].receiver + " " + t[j].amount + " " + t[j].time);
                }
            }
        }
    }
}