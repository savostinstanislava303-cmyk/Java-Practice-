package practice11;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.ConcurrentModificationException;

public class task31 {
    public static void removeNegativesWithIterator(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            Integer number = it.next();
            if (number < 0) {
                it.remove();
            }
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> data = new ArrayList<>(
                List.of(15, -3, 42, -10, 8, -1, 25)
        );
        System.out.println("Початковий список: " + data);
        try {
            for (Integer x : data) {
                if (x < 0) {
                    data.remove(x);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Виникла ConcurrentModificationException!");
            System.out.println("Причина: список змінюється під час обходу через for-each.");
        }
        removeNegativesWithIterator(data);
        System.out.println("Список після видалення від'ємних чисел: " + data);
    }
}
