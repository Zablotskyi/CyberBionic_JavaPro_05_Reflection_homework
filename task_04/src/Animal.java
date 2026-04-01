public class Animal {
    public String name = "Unknown";
    protected int age = 0;
    private boolean hasTail = false;

    @Override
    public String toString() {
        return "Animal{name='" + name + "', age=" + age + ", hasTail=" + hasTail + "}";
    }
}
