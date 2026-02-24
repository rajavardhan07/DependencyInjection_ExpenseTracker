package org.example;

public class PhoneService implements Notifications {
    @Override
    public void sendNotification(String message) {
        System.out.println("Phone call notification sent: " + message);
    }
}
