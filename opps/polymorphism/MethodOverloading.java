class Calculator{
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
}
public class MethodOverloading{
    public static void main(String[] args){
        Calculator calc = new Calculator();
        System.out.println("Sum of 2 int: "+calc.add(5, 10));
        System.out.println("Sum of 3 int: "+calc.add(5, 10,15));
        System.out.println("Sum of 2 double: "+calc.add(5.8, 10.1));
    }
}