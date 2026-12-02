package practice11;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class task33 {
    public static void splitEvenAndOdd(
            List<Integer> source,
            List<Integer> evens,
            List<Integer> odds) {
        Iterator<Integer> it = source.iterator();
        while (it.hasNext()) {
            Integer n = it.next();

            if (n % 2 == 0) {
                evens.add(n);
            } else {
                odds.add(n);
            }
        }
    }
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(
                List.of(12, 7, 4, 9, 15, 20, 3, 8, 11)
        );
        ArrayList<Integer> evens = new ArrayList<>();
        ArrayList<Integer> odds = new ArrayList<>();
        splitEvenAndOdd(numbers, evens, odds);
        System.out.println("Початковий список: " + numbers);
        System.out.println("\nПарні числа: " + evens);
        System.out.println("Кількість парних: " + evens.size());
        System.out.println("\nНепарні числа: " + odds);
        System.out.println("Кількість непарних: " + odds.size());
        int maxEven = Integer.MIN_VALUE;
        for (Integer n : evens) {
            if (n > maxEven) {
                maxEven = n;
            }
        }
        int maxOdd = Integer.MIN_VALUE;
        for (Integer n : odds) {
            if (n > maxOdd) {
                maxOdd = n;
            }
        }
        System.out.println("\nМаксимальне парне число: " + maxEven);
        System.out.println("Максимальне непарне число: " + maxOdd);
    }
}
