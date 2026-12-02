package practice11;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;
import java.util.Stack;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;

public class task28 {
    public static <E> void printElements(Iterable<E> iterable) {
        Iterator<E> iterator = iterable.iterator();
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }
        System.out.println();
    }
    public static <E> void printSummary(Collection<E> collection) {
        System.out.println("Кількість елементів: " + collection.size());
        System.out.println("Колекція порожня: " + collection.isEmpty());
    }
    public static <E> E getFirstAndLast(List<E> list) {
        E first = list.get(0);
        E last = list.get(list.size() - 1);
        System.out.println("Перший елемент: " + first);
        System.out.println("Останній елемент: " + last);
        return first;
    }
    public static void main(String[] args) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("C++");
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Apple");
        linkedList.add("Banana");
        linkedList.add("Orange");
        Vector<String> vector = new Vector<>();
        vector.add("Kyiv");
        vector.add("Lviv");
        vector.add("Odesa");
        Stack<String> stack = new Stack<>();
        stack.add("Red");
        stack.add("Green");
        stack.add("Blue");
        System.out.println("=== ArrayList ===");
        printElements(arrayList);
        printSummary(arrayList);
        getFirstAndLast(arrayList);
        System.out.println("\n=== LinkedList ===");
        printElements(linkedList);
        printSummary(linkedList);
        getFirstAndLast(linkedList);
        System.out.println("\n=== Vector ===");
        printElements(vector);
        printSummary(vector);
        getFirstAndLast(vector);
        System.out.println("\n=== Stack ===");
        printElements(stack);
        printSummary(stack);
        getFirstAndLast(stack);
    }
}
