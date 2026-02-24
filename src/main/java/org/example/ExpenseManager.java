package org.example;

public class ExpenseManager {
    PaymentService paymentService;
    Notifications notifications;
    public ExpenseManager(PaymentService p, Notifications n) {
        this.paymentService = p;
        this.notifications = n;
    }
    public void payRent(double amount){
        System.out.println("Going to pay rent");
        paymentService.pay(amount);
    }
    public void rechargeMobile(double amount){
        System.out.println("Going to recharge mobile");
        paymentService.pay(amount);
        notifications.sendNotification("");
    }
    public void payElectricityBill(double amount){
        System.out.println("Going to electricity bill");
        paymentService.pay(amount);
    }
}