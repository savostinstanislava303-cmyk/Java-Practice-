package practice11;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class task30 {
    public static void main(String[] args) {
        ArrayList<String> modules = new ArrayList<>(
                List.of("Core Java", "OOP", "Collections",
                        "Streams", "Multithreading")
        );
        Iterator<String> it = modules.iterator();
        int totalCharacters = 0;
        while (it.hasNext()) {
            String module = it.next();
            System.out.println(module);
            totalCharacters += module.length();
        }
        System.out.println("Загальна кількість символів: " + totalCharacters);
    }
}
