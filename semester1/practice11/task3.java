package practice11;

import java.util.ArrayList;
import java.util.List;
public class task3 {
    public static List<Integer> parseNumbersFromStrings(String[] inputs){
        List<Integer> numbers = new ArrayList<>();
        int sum = 0;
         for (String str : inputs) {
            try {
                int number = Integer.parseInt(str);
                sum += number;
                Integer objectNumber = Integer.valueOf(str);
                numbers.add(objectNumber);
                System.out.println("Успішно оброблено: " + str);
            } catch (NumberFormatException e) {
                System.out.println("Попередження: рядок \"" + str
                        + "\" не є коректним цілим числом.");
            }
        }
        System.out.println("\nСума чисел: " + sum);
        return numbers;
    }
    public static void main(String[] args) {
        String[] inputs = {"120", "-45", "300", "abc", "1024", ""};
        System.out.println("===== PARSEINT VS VALUEOF =====");
        List<Integer> result = parseNumbersFromStrings(inputs);
        System.out.println("\nРезультуючий список: " + result);
        System.out.println("Кількість коректних чисел: " + result.size());
    }
}
