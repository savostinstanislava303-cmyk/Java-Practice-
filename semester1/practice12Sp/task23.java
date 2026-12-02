package practice12Sp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
public class task23 {
    public static int removeDuplicatesInPlace(List<String> list) {
        Set<String> seen = new HashSet<>();
        Iterator<String> it = list.iterator();
        int removed = 0;
        while (it.hasNext()) {
            String element = it.next();

            if (!seen.add(element)) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }
    public static void main(String[] args) {
        List<String> tags = new ArrayList<>(List.of(
                "oop", "java", "set", "java",
                "iterator", "oop", "list", "set"
        ));
        System.out.println("Before: " + tags);
        int removed = removeDuplicatesInPlace(tags);
        System.out.println("After: " + tags);
        System.out.println("Removed duplicates: " + removed);
    }
}
