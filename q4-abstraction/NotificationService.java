// Name: Kyei Jonathan Kwabena
// Student ID: 22487168
// Question 4: Abstraction

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> list = new ArrayList<>();

    public void add(Notification n) {
        list.add(n);
    }

    public double sendAll() {
        double total = 0.0;
        for (Notification n : list) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                total += n.getCost();
            }
        }
        return total;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : list) {
            if (n.isValidRecipient() && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}