package practice11;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class task4 {
    public static void findMinAndMax(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            System.out.println("Список порожній або не існує.");
            return;
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (Integer number : numbers) {
            if (number == null) {
                continue;
            }
            if (number < min) {
                min = number;
            }
            if (number > max) {
                max = number;
            }
        }
        System.out.println("\nМінімальне значення: " + min);
        System.out.println("Максимальне значення: " + max);
    }
    public static void main(String[] args) {
        System.out.println("===== МЕЖІ ЧИСЛОВИХ ТИПІВ =====");
        System.out.println("\nByte:");
        System.out.println("MIN_VALUE = " + Byte.MIN_VALUE);
        System.out.println("MAX_VALUE = " + Byte.MAX_VALUE);
        System.out.println("\nShort:");
        System.out.println("MIN_VALUE = " + Short.MIN_VALUE);
        System.out.println("MAX_VALUE = " + Short.MAX_VALUE);
        System.out.println("\nInteger:");
        System.out.println("MIN_VALUE = " + Integer.MIN_VALUE);
        System.out.println("MAX_VALUE = " + Integer.MAX_VALUE);
        System.out.println("\nLong:");
        System.out.println("MIN_VALUE = " + Long.MIN_VALUE);
        System.out.println("MAX_VALUE = " + Long.MAX_VALUE);
        List<Integer> numbers = Arrays.asList(
                120, -45, 300, 1024, 0, -200, 1500
        );
        System.out.println("\nПочатковий список: " + numbers);
        findMinAndMax(numbers);
        System.out.println("\n===== ПЕРЕПОВНЕННЯ INTEGER =====");
        int maxValue = Integer.MAX_VALUE;
        System.out.println("Integer.MAX_VALUE = " + maxValue);
        System.out.println("Integer.MAX_VALUE + 1 = " + (maxValue + 1));
        System.out.println("Integer.MIN_VALUE = " + Integer.MIN_VALUE);
        System.out.println("\n===== БЕЗПЕЧНЕ ДОДАВАННЯ =====");
        int value = Integer.MAX_VALUE;
        if (value < Integer.MAX_VALUE) {
            value++;
            System.out.println("Результат: " + value);
        } else {
            System.out.println("Неможливо додати 1: досягнуто Integer.MAX_VALUE.");
        }
    }
}
