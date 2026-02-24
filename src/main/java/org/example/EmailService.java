package org.example;

public class EmailService implements Notifications{
    @Override
    public void sendNotification(String message) {
        System.out.println("Email notification sent: " + message);
    }
}
