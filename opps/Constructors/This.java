class Student{
    String name;
    int age;
    Student(){
        System.out.println("Default constructor called");
        name = "Unknown";
        age = 0;
    }
    Student(String name, int age){
        System.out.println("Parameterized constructor called");
        this.name = name;
        this.age = age;
    }
    void display(){
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}
public class This{
    public static void main(String[] args){
        Student student1 = new Student();
        student1.display();
        Student student2 = new Student("Alice", 20);
        student2.display();
    }
}