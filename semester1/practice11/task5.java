package practice11;

public class task5 {
    public static void testIntegerPool() {
        System.out.println("===== INTEGER CACHE =====");
        Integer a = 100;
        Integer b = 100;
        System.out.println("\nПерша пара (100):");
        System.out.println("a == b: " + (a == b));
        System.out.println("a.equals(b): " + a.equals(b));
        Integer x = 250;
        Integer y = 250;
        System.out.println("\nДруга пара (250):");
        System.out.println("x == y: " + (x == y));
        System.out.println("x.equals(y): " + x.equals(y));
    }
    public static void main(String[] args) {
        testIntegerPool();
    }
}
