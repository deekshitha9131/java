class Student{
    String name;
    int age;
    Student(){
        System.out.println("Default constructor called");
        name = "Unknown";
        age = 0;
    }
    Student(String n, int a){
        System.out.println("Parameterized constructor called");
        name = n;
        age = a;
    }
    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
public class Parameterized{
    public static void main(String[] args){
        Student student1 = new Student();
        student1.display();
        Student student2 = new Student("Alice", 20);
        student2.display();
    }
}