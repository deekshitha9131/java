class Student{
    static String college = "ABC";
    String name;
    Student(String name){
        this.name = name;
    }
}
public class Static{
    public static void main(String[] args){
        Student student1 = new Student("Alice");
        Student student2 = new Student("Bob");
        System.out.println("Student 1: " + student1.name + ", College: " + Student.college);
        System.out.println("Student 2: " + student2.name + ", College: " + Student.college);
    }
}