abstract class Vehicle {
    abstract void start();
    Vehicle() {
        System.out.println("Vehicle constructor called.");
    }
    void stop(){
        System.out.println("Vehicle stopped.");
    }
}
class Car extends Vehicle{
    void start(){
        System.out.println("Car started.");
    }
}
class Bike extends Vehicle{
    void start(){
        System.out.println("Bike started.");
    }
}
public class Abstract{
    public static void main(String[] args){
        Vehicle car = new Car();   //constructor of Vehicle is called first, then constructor of Car is called
        Vehicle bike = new Bike(); // constructor of Vehicle is called first, then constructor of Bike is called
        car.start();
        car.stop();
        bike.start();
        bike.stop();
    }
}