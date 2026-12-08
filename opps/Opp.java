class Car{           //class
    String brand;    //Attributes
    String color;
    void start(){    //method
        System.out.println("Car is starting");
    }
}
public class Opp{
    public static void main(String[] args){
        Car car1 = new Car();   //object
        car1.brand = "Toyota";
        car1.color = "Red";
        System.out.println("Brand: " + car1.brand);
        System.out.println("Color: " + car1.color);
        car1.start();
    }
}