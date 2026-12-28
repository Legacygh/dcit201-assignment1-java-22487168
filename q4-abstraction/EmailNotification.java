// Name: Kyei Jonathan Kwabena
// Student ID: 22487168
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message, String longMessage) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int atIndex = r.indexOf('@');
        int dotIndex = r.indexOf('.', atIndex + 1);
        return atIndex > 0 && dotIndex > atIndex + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}
