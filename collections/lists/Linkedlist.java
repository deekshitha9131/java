import java.util.*;
public class Linkedlist{
    public static void main(String[] args){
        LinkedList <String> names = new LinkedList<>();
        names.add("Deeksh");
        names.addFirst("Sai");
        names.addLast("Ravi");
        System.out.println(names);  
        System.out.println(names.get(1));                    
        System.out.println(names.size());
        System.out.println(names.isEmpty());
        System.out.println(names.contains("Ravi"));
        names.remove(1);
        System.out.println(names);
        names.removeFirst();
        System.out.println(names);
        names.add("Harish");
        names.add("Seetha");
        names.removeLast();
    }
}