// Java does not support multiple inheritance through classes
// However, it supports multiple inheritance through interfaces
interface Father{
    void fatherProperty();
}
interface Mother{
    void motherProperty();
}
class Child implements Father, Mother{
    public void fatherProperty(){
        System.out.println("Father's property");
    }
    public void motherProperty(){
        System.out.println("Mother's property");
    }
    public void mine(){
        System.out.println("Mine");
    }
}
public class Multiple{
    public static void main(String[] args){
        Child c = new Child();
        c.fatherProperty();
        c.motherProperty();
        c.mine();
    }
}