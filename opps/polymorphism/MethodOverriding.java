class Animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends Animal{
    void sound(){
        System.out.println("Cat meows");
    }
}
public class MethodOverriding{
    public static void main(String[] args){
        Animal animal1 = new Animal();
        Dog animal2 = new Dog();
        Cat animal3 = new Cat();
        // Dog dog = new Animal();      does not work
        // Animal animal = new Dog();   works
        animal1.sound();
        animal2.sound();
        animal3.sound();
    }
}