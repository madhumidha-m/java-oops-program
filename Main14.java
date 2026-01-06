
class Payment {

    void pay(double amount) {
        System.out.println("Generic payment of amount: " + amount);
    }
}


class CreditCardPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid using Credit Card: " + amount);
    }
}


class UPIPayment extends Payment {

    @Override
    void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}


public class Main14 {
    public static void main(String[] args) {

        Payment p;

        p = new CreditCardPayment();   
        p.pay(500);

        p = new UPIPayment();          
        p.pay(1000);
    }
}