//Завдання 2
//Напишіть програму, яка виводитиме всю інформацію про клас, користувач сам вибирає, який саме клас цікавить.
import java.lang.reflect.*;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final List<String> COMMON_PACKAGES = List.of(
            "java.lang", "java.util", "java.io", "java.time", "java.math", "java.net"
    );

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть назву класу (наприклад String або java.util.ArrayList): ");
        String input = scanner.nextLine().trim();

        try {
            Class<?> infoClass = findClass(input);
            printClassInfo(infoClass);
        } catch (ClassNotFoundException e) {
            System.out.println("Клас не знайдено: " + input);
            System.out.println("Приклад: String, Integer, ArrayList, java.util.HashMap");
        }
    }

    private static Class<?> findClass(String name) throws ClassNotFoundException {
        if (name.contains(".")) {
            return Class.forName(name);
        }

        for (String p : COMMON_PACKAGES) {
            try {
                return Class.forName(p + "." + name);
            } catch (ClassNotFoundException ignored) {}
        }

        throw new ClassNotFoundException(name);
    }

    private static void printClassInfo(Class<?> infoClass) {
        System.out.println("\n=== ІНФОРМАЦІЯ ПРО КЛАС ===");
        System.out.println("Повне ім'я класу: " + infoClass.getName());
        System.out.println("ім'я класу: " + infoClass.getSimpleName());
        System.out.println("Пакет: " + (infoClass.getPackage() != null ? infoClass.getPackage().getName() : "(default)"));
        System.out.println("Модифікатор: " + Modifier.toString(infoClass.getModifiers()));
        System.out.println("Чи є клас інтерфейсом: " + infoClass.isInterface());
        System.out.println("Чи є списком: " + infoClass.isEnum());
        System.out.println("Чи є клас record: " + infoClass.isRecord());

        System.out.println("\n--- Superclass ---");
        Class<?> superClass = infoClass.getSuperclass();
        System.out.println(superClass != null ? superClass.getName() : "(none)");

        System.out.println("\n--- Interfaces ---");
        Class<?>[] interfaces = infoClass.getInterfaces();
        if (interfaces.length == 0) System.out.println("(none)");
        for (Class<?> i : interfaces) System.out.println(i.getName());

        System.out.println("\n--- Fields (declared) ---");
        Field[] fields = infoClass.getDeclaredFields();
        if (fields.length == 0) System.out.println("(none)");
        for (Field f : fields) {
            System.out.println(Modifier.toString(f.getModifiers()) + " " +
                    f.getType().getSimpleName() + " " + f.getName());
        }

        System.out.println("\n--- Constructors (declared) ---");
        Constructor<?>[] constructors = infoClass.getDeclaredConstructors();
        if (constructors.length == 0) System.out.println("(none)");
        for (Constructor<?> c : constructors) {
            System.out.println(Modifier.toString(c.getModifiers()) + " " +
                    infoClass.getSimpleName() + "(" + paramsToString(c.getParameterTypes()) + ")");
        }

        System.out.println("\n--- Methods (declared) ---");
        Method[] methods = infoClass.getDeclaredMethods();
        if (methods.length == 0) System.out.println("(none)");
        for (Method m : methods) {
            System.out.println(Modifier.toString(m.getModifiers()) + " " +
                    m.getReturnType().getSimpleName() + " " +
                    m.getName() + "(" + paramsToString(m.getParameterTypes()) + ")");
        }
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
