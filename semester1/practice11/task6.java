package practice11;
import java.util.ArrayList;
import java.util.List;

public class task6 {
    public static int sumIgnoringNulls(List<Integer> list) {
        int sum = 0;
        for (Integer element : list) {

            if (element != null) {
                int number = element; // Безпечний Unboxing
                sum += number;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        System.out.println("===== SAFE UNBOXING =====");
        ArrayList<Integer> temperatures = new ArrayList<>();
        temperatures.add(18);
        temperatures.add(22);
        temperatures.add(null);
        temperatures.add(15);
        temperatures.add(null);
        temperatures.add(20);
        System.out.println("Температури: " + temperatures);
        System.out.println("\n1. Небезпечний Unboxing:");
        try {
            int t = temperatures.get(2);
            System.out.println("Температура: " + t);
        } catch (NullPointerException e) {
            System.out.println("Перехоплено NullPointerException!");
            System.out.println("Причина: неможливо виконати null.intValue().");
        }
        System.out.println("\n2. Безпечний Unboxing:");
        int sum = sumIgnoringNulls(temperatures);
        System.out.println("Сума температур без null: " + sum);
    }
}

