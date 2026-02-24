package org.example;

public class PaymentFactory {
    private static UPIPaymentService upi = new UPIPaymentService();
    private static CreditCardPaymentService cc = new CreditCardPaymentService();
    
    public static PaymentService getPaymentService(int ch){
        switch(ch){
            case 1:
                return upi;
            case 2:
                return cc;
        }
        return null;
    }
}
