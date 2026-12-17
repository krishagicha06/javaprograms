/*4. Notification Delivery Service

Setup:

Create an abstract class NotificationSender with:

* A concrete method send(String recipient, String message) that formats the message and calls deliver(recipient, formattedMessage).
* An abstract method deliver(String recipient, String message).

Implement EmailNotification and SMSNotification subclasses to handle the specific delivery logic.

Task:
Create a NotificationSender reference pointing to an EmailNotification object and send a notification.*/
abstract class NotificationSender {
    
    public void send(String recipient, String message) {
        String formattedMessage = "[NOTIFICATION] " + message;
        
        deliver(recipient, formattedMessage);
    }
    
    abstract void deliver(String recipient, String message);
}

class EmailNotification extends NotificationSender {
     void deliver(String recipient, String message) {
        System.out.println("Sending Email to " + recipient + ": " + message);
    }
}

class SMSNotification extends NotificationSender {
    void deliver(String recipient, String message) {
        System.out.println("Sending SMS to " + recipient + ": " + message);
    }
}

public class NotificationAbstraction {
    public static void main(String[] args) {

        NotificationSender sender = new EmailNotification();
        
        
        sender.send("user@example.com", "Your order has been shipped!");
    }
}