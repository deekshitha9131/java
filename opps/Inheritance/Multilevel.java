class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}
class Puppy extends Dog{
    void weep(){
        System.out.println("Puppy is weeping");
    }
}
public class Multilevel{
    public static void main(String[] args){
        Puppy puppy = new Puppy();
        puppy.eat();  // Inherited from Animal class
        puppy.bark(); // Inherited from Dog class
        puppy.weep(); // Defined in Puppy class
    }
}