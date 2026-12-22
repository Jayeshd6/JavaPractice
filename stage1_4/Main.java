/*

1. Interface
An interface defines a contract that implementing classes must follow.

Example:
interface NotificationSender {

    void send(String message);
}

Any class implementing this interface must provide the send() method.
class EmailSender implements NotificationSender {

    public void send(String message) {
        System.out.println("Email: " + message);
    }
}


2. Polymorphism
Polymorphism means one interface reference can hold objects of 
different implementing classes.
NotificationSender sender;

sender = new EmailSender();
sender.send("Hello");

sender = new SmsSender();
sender.send("Hello");
The same method call behaves differently depending on the actual object.


*/

package stage1_4;

import java.util.function.Supplier;

interface NotificationSender {
    void send(String recipent, String message);
}

// Email implementation
class EmailSender implements NotificationSender {
    @Override
    public void send(String recipent, String message) {
        System.out.println("Sending Email............");

        System.out.println("To" + recipent);
        System.out.println("Message" + message);
    }
}

// Push Notification Implementation
class PushSender implements NotificationSender {
    @Override
    public void send(String recipent, String message) {
        System.out.println("Sending Email............");

        System.out.println("To" + recipent);
        System.out.println("Message" + message);
    }
}

// sms sender
class SmsSender implements NotificationSender {
    @Override
    public void send(String recipent, String message) {
        System.out.println("Sending Sms............");

        System.out.println("To" + recipent);
        System.out.println("Message" + message);
    }
}

enum NotificationType {
    // This means the EMAIL constant is associated with the creation of an
    // EmailSender object.
    // Instead of storing only constant names, each enum constant stores a Supplier.
    EMAIL(EmailSender::new),
    SMS(SmsSender::new),
    PUSH(PushSender::new);

    private final Supplier<NotificationSender> factory;

    // The constructor:stores the corresponding object creator -->> factory.
    NotificationType(Supplier<NotificationSender> factory) {
        this.factory = factory;
    }

    // creates and returns the correct notification object.
    public NotificationSender createSender() {
        return factory.get();
    }

}

class Notificationfactory {
    // static means we can call this method using the class name without creating a
    // Factory object.

    // NotificationSender
    // This is the return type of our method.

    // It means the method will return an object that implements the
    // NotificationSender interface.
    public static NotificationSender getsSender(NotificationType type){
        if(type==null){
            throw new IllegalArgumentException(
                "Notification cannot be null"
            );
        }

        return type.createSender();

    }

}


public class Main {
    public static void main(String[] args) {
        NotificationSender email = Notificationfactory.getsSender(NotificationType.EMAIL);
         email.send(
            "jayesh@example.com",
            "Welcome to our application!"
        );
    }
}

/*
 * 1. What is an Enum in Java?
 * An enum is a special Java data type used to represent a fixed set of constants.
 * 
 * For example, imagine a notification system. We support only three
 * notification types:
 * - EMAIL
 * - SMS
 * - PUSH
 * These are fixed options.
 * Java enums can contain:
 * - Variables
 * - Constructors
 * - Methods
 * - Different behavior for each constant
 * 
 * But what if we want each constant to know how to create its corresponding
 * notification object?
 * Each notification type has its own object-creation behavior. 
 * 
 * 
 * Enum constant Associated class
 * EMAIL EmailSender
 * SMS SmsSender
 * PUSH PushSender
 * 
 * 
 * EmailSender::new
 * This is called a constructor reference.
 * 
 * It is a shorter way of representing:
 * () -> new EmailSender()
 * 
 * 
 * 
 * Supplier is a built-in Java functional interface.
 * It provides a value without accepting any input.
 * 
 * Supplier can create objects.
 * Supplier<EmailSender> supplier = () -> new EmailSender();
 * 
 * 
 * Whenever we call:
 * supplier.get();
 * A new EmailSender object is created.
 * 
 * 
 * 
 * NotificationFactory.getSender(NotificationType.EMAIL);
 * The following happens:
 * 
 * Step 1: The Factory receives NotificationType.EMAIL.
 * 
 * Step 2: It checks whether the type is null.
 * 
 * Step 3: It calls:
 * type.createSender();
 * 
 * 
 * Since type is EMAIL, this is equivalent to:
 * NotificationType.EMAIL.createSender();
 * 
 * 
 * Step 4: Inside createSender():
 * return factory.get();
 * 
 * 
 * For EMAIL, the Supplier contains:
 * EmailSender::new
 * 
 * 
 * So get() creates a new EmailSender object.
 * 
 * Step 5: The Factory returns that object.
 * 
 * 
 * 
 * 
 */
