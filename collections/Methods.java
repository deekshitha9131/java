import java.lang.reflect.Method;
import java.util.*;

public class Methods {
    public static void main(String[] args) {

        Class<?> cls = Stack.class;

        for (Method method : cls.getMethods()) {
            System.out.println(method.getName());
        }
    }
}