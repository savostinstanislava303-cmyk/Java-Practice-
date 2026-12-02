package practice11;
import java.util.ArrayList;
import java.util.List;

public class task22 {
    public static <T> ArrayList<T> deduplicate(List<T> source) {
        ArrayList<T> unique = new ArrayList<>();
        for (T item : source) {
            if (!unique.contains(item)) {
                unique.add(item);
            }
        }
        return unique;
    }
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(
                List.of(5, 12, 5, 8, 12, 20, 5)
        );
        System.out.println("Початкові числа: " + numbers);
        System.out.println("Без дублікатів: " + deduplicate(numbers));
        ArrayList<String> words = new ArrayList<>(
                List.of("Java", "Python", "Java", "C++", "Python")
        );
        System.out.println("\nПочаткові слова: " + words);
        System.out.println("Без дублікатів: " + deduplicate(words));
    }
}

