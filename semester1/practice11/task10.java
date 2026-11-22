package practice11;
import java.util.ArrayList;
import java.util.List;
public class task10 {
    public static List<Integer> traceArrayListCapacity(int elementsCount) {
        List<Integer> capacityHistory = new ArrayList<>();
        int capacity = 0;
        int size = 0;
        for (int i = 1; i <= elementsCount; i++) {
            if (capacity == 0) {
                capacity = 10;
                capacityHistory.add(capacity);

                System.out.println("Перше додавання: capacity = " + capacity);
            }
            size++;
            if (size > capacity) {
                int oldCapacity = capacity;
                capacity = oldCapacity + (oldCapacity >> 1);
                capacityHistory.add(capacity);
                System.out.println(
                    "Додавання елемента №" + i
                    + ": розширення " + oldCapacity
                    + " -> " + capacity
                );
            }
        }
        System.out.println("\nІсторія зміни ємності: " + capacityHistory);
        return capacityHistory;
    }
    public static void main(String[] args) {
        traceArrayListCapacity(100);

    }
}

