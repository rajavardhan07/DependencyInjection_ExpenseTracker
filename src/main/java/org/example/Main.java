package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Select Payment Method:\n1: UPI\n2: Credit Card");
        int paymentChoice = sc.nextInt();
        
        System.out.println("Select Notification Method:\n1: Email\n2: SMS\n3: Phone");
        int notificationChoice = sc.nextInt();
        
        PaymentService p = PaymentFactory.getPaymentService(paymentChoice);
        Notifications n = NotificationFactory.getNotification(notificationChoice);
        
        ExpenseManager em = new ExpenseManager(p, n);
        em.payRent(8500);
        em.payElectricityBill(400);
        em.rechargeMobile(200);
    }
}