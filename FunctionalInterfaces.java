@FunctionalInterface
interface A{
    void show(int x);
}
public class FunctionalInterfaces {
    public static void main(String[] args) {
        A obj = (int x) -> System.out.println("Hello" + x);
        obj.show(10);
    }
}