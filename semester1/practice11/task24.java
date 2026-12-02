package practice11;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class task24 {
    public static int replaceAllValues(
            List<String> list, String oldValue, String newValue) {
        int count = 0;
        for (int i = 0; i < list.size(); i++) {

            if (Objects.equals(list.get(i), oldValue)) {
                list.set(i, newValue);
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        ArrayList<String> words = new ArrayList<>(
                List.of("Java", "Python", "Java", "C++", "Java", "JavaScript")
        );
        System.out.println("Початковий список: " + words);
        int replacements = replaceAllValues(words, "Java", "Kotlin");
        System.out.println("Оновлений список: " + words);
        System.out.println("Кількість замін: " + replacements);
    }
}

