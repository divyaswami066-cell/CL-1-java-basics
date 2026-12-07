
class Notification {

    void sendNotification() {
        System.out.println("Sending a notification...");
    }
}

class EmailNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("Email Notification: Your order has been confirmed.");
    }
}

class SMSNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("SMS Notification: Your OTP is 123456.");
    }
}

class PushNotification extends Notification {

    @Override
    void sendNotification() {
        System.out.println("Push Notification: You have a new message.");
    }
}

public class NotificationApp {
    public static void main(String[] args) {

        Notification n;

        n = new EmailNotification();
        n.sendNotification();

        n = new SMSNotification();
        n.sendNotification();

        n = new PushNotification();
        n.sendNotification();
    }
}
