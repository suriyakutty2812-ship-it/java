
interface Payment {

    void pay(double amount);
}

class UPI implements Payment {

    public void pay(double amount) {
        System.out.println("UPI Payment: Rs." + amount);
    }
}

class CreditCard implements Payment {

    public void pay(double amount) {
        System.out.println("Credit Card Payment: Rs." + amount);
    }
}

class InterfaceDemo {

    public static void main(String[] args) {

        Payment p1 = new UPI();
        Payment p2 = new CreditCard();

        p1.pay(500);
        p2.pay(1000);
    }
}
