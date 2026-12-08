
import java.util.*;
public class Arraylist{
    public static void main(String[] args){
        ArrayList <String> names = new ArrayList<>();
        names.add("deeksh");
        names.add("Sai");
        names.add("Ravi");                                  
        System.out.println(names);                          //add
        System.out.println(names.get(1));                   //remove
        names.remove(1);                                    //get
        System.out.println(names);                          //size
        names.set(0,"Hari");                                //set
        names.add(1,"Mahi");                                //isEmpty
        System.out.println(names);                          //contains
        System.out.println(names.size());                   //indexOf
        System.out.println(names.isEmpty());                //clear
        System.out.println(names.contains("Ravi"));
        System.out.println(names.indexOf("Ravi"));
        names.clear();
        System.out.println(names);
    }
}