// Final variable -> cannot be reassigned
// Final method   -> cannot be overridden
// Final class    -> cannot be extended

final class Final{
    final int x = 5;
    // x = 10;   error
    final void display(){
        System.out.println("This is a final method");
    }
}
// class Child extends Final; error