class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog makes a sound");
    }
}
class Cat extends Animal{
    void meow(){
        System.out.println("Cat meows");
    }
}
public class Hierarchical{
    public static void main(String[] args){
        Dog dog = new Dog();
        dog.eat();  // Inherited from Animal class
        dog.bark(); // Defined in Dog class

        Cat cat = new Cat();
        cat.eat();  // Inherited from Animal class
        cat.meow(); // Defined in Cat class
    }
}