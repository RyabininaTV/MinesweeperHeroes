// TestAPI.java
import com.battle.heroes.army.Unit;
import java.lang.reflect.Method;

public class TestAPI {
    public static void main(String[] args) throws Exception {
        Class<?> unitClass = Unit.class;

        System.out.println("=== Методы класса Unit ===");
        for (Method method : unitClass.getDeclaredMethods()) {
            System.out.println(method.getName() + " -> " + method.getReturnType());
        }

        System.out.println("\n=== Поля класса Unit ===");
        for (java.lang.reflect.Field field : unitClass.getDeclaredFields()) {
            System.out.println(field.getName() + " -> " + field.getType());
        }
    }
}