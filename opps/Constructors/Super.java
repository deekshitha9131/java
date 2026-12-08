class Animal {
    String name = "Animal";
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal {
    String name = "Dog";
    void display() {
        System.out.println(super.name); // Accessing parent class variable
        super.sound(); // Calling parent class method
        System.out.println(this.name); // Accessing current class variable
    }
}
public class Super {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.display();
    }
}