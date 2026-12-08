interface Payment{
    // Payment(){
    //     System.out.println("Payment interface constructor");
    // }
    // Raises an error because interfaces cannot have constructors
    void pay();
}
class UPI implements Payment{
    public void pay(){
        System.out.println("Payment done using UPI");
    }
}
class CreditCard implements Payment{
    public void pay(){
        System.out.println("Payment done using Credit Card");
    }
}
public class Interface{
    public static void main(String[] args){
        Payment upiPayment = new UPI();
        Payment cardPayment = new CreditCard();
        upiPayment.pay();
        cardPayment.pay();
    }
}