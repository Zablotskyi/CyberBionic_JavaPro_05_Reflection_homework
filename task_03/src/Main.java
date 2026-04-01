import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

//Завдання 3

//Створіть клас, в ньому визначте 3 поля, до цих полів створіть конструктори та методи. Використовуючи рефлексію

//отримайте всю інформацію про поля, методи, конструктори, а також модифікатори доступу.
public class Main {
    public static Class<Reflection> infoClass = Reflection.class;

    public static void main(String[] args) {
        System.out.println("Поля: ");
        Field[] fields = infoClass.getDeclaredFields();
        for (Field f : fields) {
            System.out.println(
                    Modifier.toString(f.getModifiers()) + " " +
                            f.getType().getSimpleName() + " " +
                            f.getName()
            );
        }

        System.out.println("Методи: ");
        Method[] methods = infoClass.getDeclaredMethods();
        for (Method m : methods) {
            System.out.println(
                    Modifier.toString(m.getModifiers()) + " " +
                            m.getReturnType().getSimpleName() + " " +
                            m.getName() + "(" +
                            paramsToString(m.getParameterTypes()) + ")"
            );
        }

        System.out.println("Конструктори: ");
        Constructor<?>[] constructors = infoClass.getDeclaredConstructors();
        for (Constructor<?> c : constructors) {
            System.out.println(
                    Modifier.toString(c.getModifiers()) + " " +
                            infoClass.getSimpleName() + "(" +
                            paramsToString(c.getParameterTypes()) + ")"
            );
        }

        System.out.println("Модифікатори: ");
        System.out.println("Name: " + infoClass.getName());
        System.out.println("Modifiers: " + Modifier.toString(infoClass.getModifiers()));
    }

    private static String paramsToString(Class<?>[] params) {
        if (params.length == 0) return "";
        return Arrays.toString(params)
                .replace("[", "")
                .replace("]", "")
                .replace("class ", "")
                .replace("interface ", "");
    }
}
