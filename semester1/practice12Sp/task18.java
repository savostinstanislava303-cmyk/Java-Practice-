package practice12Sp;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class task18 {
      public static void main(String[] args) {
          List<Integer> numbers = new ArrayList<>(List.of(10, 15, 22, 33, 40, 55, 60));
          System.out.println("Початковий список: "+numbers);
           System.out.println("\nСпроба видалення через for-each:");
        try {
            for (Integer n : numbers) {
                if (n % 2 != 0) {
                    numbers.remove(n);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println(
                    "Помилка! ConcurrentModificationException: "
                    + "не можна змінювати список під час обходу for-each."
            );
        }
        System.out.println("Список після помилки: " + numbers);
        List<Integer> correctNumbers = new ArrayList<>(
                List.of(10, 15, 22, 33, 40, 55, 60)
        );
        System.out.println("\nПравильне видалення через Iterator:");
        Iterator<Integer> it = correctNumbers.iterator();
        while (it.hasNext()) {
            Integer n = it.next();
            if (n % 2 != 0) {
                it.remove();
            }
        }
        System.out.println("Фінальний список: " + correctNumbers);
    }
}
