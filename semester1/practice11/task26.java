package practice11;
import java.util.ArrayList;
public class task26 {
    public static void demonstrateVarDiamondDanger() {
        var unsafeList = new ArrayList<>();
        unsafeList.add(42);
        unsafeList.add("Java");
        unsafeList.add(true);
        System.out.println("Небезпечний список: " + unsafeList);
        try {
            for (Object item : unsafeList) {
                Integer number = (Integer) item;
                System.out.println("Число: " + number);
            }
        } catch (ClassCastException e) {
            System.out.println("Помилка: неможливо привести елемент до Integer!");
            System.out.println("Тип помилки: " + e.getClass().getSimpleName());
        }
        var safeList = new ArrayList<Integer>();
        safeList.add(10);
        safeList.add(20);
        safeList.add(30);
        System.out.println("Безпечний список: " + safeList);
    }
    public static void main(String[] args) {
        demonstrateVarDiamondDanger();
    }
}
