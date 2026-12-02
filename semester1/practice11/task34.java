package practice11;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
public class task34 {
    public static int removeInRange(List<Integer> list, int min, int max){
        Iterator<Integer> it = list.iterator();
        int removedCount = 0;
        while (it.hasNext()) {
            Integer number = it.next();
            if (number >= min && number <= max) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(
                List.of(5, 12, 18, 23, 7, 30, 15, 42, 9, 25)
        );
        System.out.println("Початковий список: " + numbers);
        int removed = removeInRange(numbers, 10, 25);
        System.out.println("Кількість видалених елементів: " + removed);
        System.out.println("Список після видалення: " + numbers);
    }
}
