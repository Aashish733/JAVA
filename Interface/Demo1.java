package Interface;

//Why we need Interface in JAVA

//We use interfaces to achieve abstraction, loose coupling, polymorphism, and to define a common contract that multiple classes can implement independently.

interface Payment{
  void pay(double amount);
}

class UPI implements Payment{
  public void pay(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}

class CreditCard implements  Payment{
  public void pay(double amount) {
        System.out.println("Paid using CreditCard: " + amount);
    }
}

class Paypal implements Payment{
  public void pay(double amount) {
        System.out.println("Paid using Paypal: " + amount);
    }
}

public class Demo1 {
  public  static void main (String a[]){

    Payment p;
    p = new UPI();
    p.pay(100);

    p= new CreditCard();
    p.pay(1000);

    p= new Paypal();
    p.pay(500);

  }
}
