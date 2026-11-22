package practice11;
import java.util.ArrayList;
import java.util.List;
public class task13 {
    public static void main(String[] args) {
        ArrayList<Integer> speeds = new ArrayList<>(
                List.of(60, 85, 110, 95, 130)
        );
        System.out.println("Перша швидкість: " + speeds.get(0));
        System.out.println("Центральна швидкість: " + speeds.get(speeds.size() / 2));
        System.out.println("Остання швидкість: " + speeds.get(speeds.size() - 1));
        System.out.println("\nПеревищення швидкості:");
        for (int i = 0; i < speeds.size(); i++) {
            if (speeds.get(i) > 100) {
                int oldSpeed = speeds.set(i, 100);

                System.out.println(
                        "Було: " + oldSpeed + " км/год, стало: 100 км/год"
                );
            }
        }
        System.out.println("\nОновлений список швидкостей: " + speeds);
    }
}