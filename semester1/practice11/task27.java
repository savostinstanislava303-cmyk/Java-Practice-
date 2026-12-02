package practice11;
    import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;
import java.util.Stack;
import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Set;
import java.util.Queue;
import java.util.Collection;

public class task27 {
    public static void exploreCollectionHierarchy() {
        ArrayList<String> arrayList = new ArrayList<>();
        LinkedList<String> linkedList = new LinkedList<>();
        Vector<String> vector = new Vector<>();
        Stack<String> stack = new Stack<>();
        HashSet<String> hashSet = new HashSet<>();
        ArrayDeque<String> arrayDeque = new ArrayDeque<>();
        Object[] collections = {
                arrayList, linkedList, vector,
                stack, hashSet, arrayDeque
        };
        String[] names = {
                "ArrayList", "LinkedList", "Vector",
                "Stack", "HashSet", "ArrayDeque"
        };
        for (int i = 0; i < collections.length; i++) {
            Object collection = collections[i];
            System.out.println("\n" + names[i] + ":");
            System.out.println("Collection: "
                    + (collection instanceof Collection));
            System.out.println("Iterable: "
                    + (collection instanceof Iterable));
            if (collection instanceof List) {
                System.out.println("List: true");
            } else if (collection instanceof Set) {
                System.out.println("Set: true");
            } else if (collection instanceof Queue) {
                System.out.println("Queue: true");
            }
        }
    }
    public static void main(String[] args) {
        exploreCollectionHierarchy();
    }
}
