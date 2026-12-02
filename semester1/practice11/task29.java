package practice11;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;
import java.util.Stack;

public class task29 {
    public static void main(String[] args) {
        System.out.println("=== ArrayList ===");
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Java");
        arrayList.add("Python");
        arrayList.add("C++");
        System.out.println("Другий елемент: " + arrayList.get(1));
        System.out.println("Увесь список: " + arrayList);
        System.out.println("\n=== LinkedList ===");
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.addFirst("Початок");
        linkedList.addLast("Кінець");
        linkedList.addFirst("Новий початок");
        linkedList.addLast("Новий кінець");
        System.out.println("Список: " + linkedList);
        System.out.println("\n=== Vector ===");
        Vector<String> vector = new Vector<>();
        vector.addElement("Київ");
        vector.addElement("Львів");
        vector.addElement("Одеса");
        System.out.println("Другий елемент: " + vector.elementAt(1));
        System.out.println("Увесь список: " + vector);
        System.out.println("\n=== Stack ===");
        Stack<String> stack = new Stack<>();
        stack.push("Книга 1");
        stack.push("Книга 2");
        stack.push("Книга 3");
        System.out.println("Верхня книга: " + stack.peek());
        System.out.println("Дістаємо книги зі стеку:");
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
        System.out.println("Стек порожній: " + stack.isEmpty());
    }
}
