class Animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class Dog extends Animal{
    void eat(){
        System.out.println("Dog is barking");
    }
}
interface Pet{
    void play();
}