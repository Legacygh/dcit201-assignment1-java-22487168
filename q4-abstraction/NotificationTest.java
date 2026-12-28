// Name: Kyei Jonathan Kwabena
// Student ID:22487168
// Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear student, this is a reminder that your DCIT 201 assignment is due today. "
                + "Please double check that your GitHub repository is public, has at least five commits, "
                + "and contains your README and all four folders before uploading the ZIP to Sakai.";

        service.add(new SmsNotification("0241234567", longMessage));
        service.add(new EmailNotification("student@ug.edu.gh", "Mid-semester timetable released."));
        service.add(new PushNotification("tok_phone_123456", "New quiz posted on Sakai."));
        service.add(new SmsNotification("02412", "Invalid SMS test."));

        double total = service.sendAll();
        System.out.printf("Total valid cost: GHS %.2f%n%n", total);

        service.scheduleAll("2026-12-28 14:00");
    }

    private static abstract class Notification {
        protected final String recipient;
        protected final String message;

        protected Notification(String recipient, String message) {
            this.recipient = recipient;
            this.message = message;
        }

        public abstract boolean isValid();

        public abstract double send();

        public abstract void schedule(String date);
    }

    private static class SmsNotification extends Notification {
        SmsNotification(String recipient, String message) {
            super(recipient, message);
        }

        @Override
        public boolean isValid() {
            return recipient != null && recipient.matches("\\d{10}");
        }

        @Override
        public double send() {
            if (!isValid()) {
                System.out.println("Invalid SMS: " + recipient);
                return 0.0;
            }

            int segments = Math.max(1, (message.length() + 159) / 160);
            double cost = segments * 0.15;
            System.out.printf("SMS to %s: %d segment(s), GHS %.2f%n", recipient, segments, cost);
            return cost;
        }

        @Override
        public void schedule(String date) {
            System.out.println("Scheduled SMS for " + recipient + " at " + date);
        }
    }

    private static class EmailNotification extends Notification {
        EmailNotification(String recipient, String message) {
            super(recipient, message);
        }

        @Override
        public boolean isValid() {
            return recipient != null && recipient.matches("^[\\w.-]+@[\\w.-]+\\.[A-Za-z]{2,}$");
        }

        @Override
        public double send() {
            if (!isValid()) {
                System.out.println("Invalid email: " + recipient);
                return 0.0;
            }

            double cost = 0.05;
            System.out.printf("Email to %s: GHS %.2f%n", recipient, cost);
            return cost;
        }

        @Override
        public void schedule(String date) {
            System.out.println("Scheduled Email for " + recipient + " at " + date);
        }
    }

    private static class PushNotification extends Notification {
        PushNotification(String recipient, String message) {
            super(recipient, message);
        }

        @Override
        public boolean isValid() {
            return recipient != null && !recipient.trim().isEmpty();
        }

        @Override
        public double send() {
            if (!isValid()) {
                System.out.println("Invalid push token: " + recipient);
                return 0.0;
            }

            double cost = 0.02;
            System.out.printf("Push to %s: GHS %.2f%n", recipient, cost);
            return cost;
        }

        @Override
        public void schedule(String date) {
            System.out.println("Scheduled Push for " + recipient + " at " + date);
        }
    }

    private static class NotificationService {
        private final java.util.ArrayList<Notification> notifications = new java.util.ArrayList<>();

        void add(Notification notification) {
            notifications.add(notification);
        }

        double sendAll() {
            double total = 0.0;
            for (Notification notification : notifications) {
                total += notification.send();
            }
            return total;
        }

        void scheduleAll(String date) {
            for (Notification notification : notifications) {
                notification.schedule(date);
            }
        }
    }
}