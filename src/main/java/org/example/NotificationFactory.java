package org.example;

public class NotificationFactory {
    private static EmailService emailService = new EmailService();
    private static SMSService smsService = new SMSService();
    private static PhoneService phoneService = new PhoneService();
    
    public static Notifications getNotification(int ch){
        switch(ch){
            case 1:
                return emailService;
            case 2:
                return smsService;
            case 3:
                return phoneService;
        }
        return emailService;
    }
}