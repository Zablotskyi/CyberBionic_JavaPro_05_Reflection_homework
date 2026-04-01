import java.lang.reflect.Field;

public class Cat {
    public static void main(String[] args) {
        Animal animal = new Animal();
        System.out.println("До змін:  " + animal);

        try {
            Field[] fields = Animal.class.getDeclaredFields();

            for (Field field : fields) {
                field.setAccessible(true);

                if (field.getType() == String.class) {
                    field.set(animal, "Tom");
                } else if (field.getType() == int.class) {
                    field.setInt(animal, 5);
                } else if (field.getType() == boolean.class) {
                    field.setBoolean(animal, true);
                }
            }

            System.out.println("Після змін: " + animal);

        } catch (IllegalAccessException e) {
            System.out.println("Помилка доступу: " + e.getMessage());
        }
    }
}
