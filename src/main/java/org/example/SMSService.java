package org.example;

public class SMSService implements Notifications {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS notification sent: " + message);
    }
}
