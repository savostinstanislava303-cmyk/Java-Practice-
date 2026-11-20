package practice11;
import java.util.ArrayList;
import java.util.List;

public class task7 {
    public static List<Integer> extractDigitsFromText(String text) {
        List<Integer> digits = new ArrayList<>();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch)) {
                int digit = Character.getNumericValue(ch);
                digits.add(digit);
            }
        }
        return digits;
    }
    public static void main(String[] args) {
        System.out.println("===== CHARACTER ТА DOUBLE =====");
        String text = "Server-04: CPU 85%, RAM 16GB";
        System.out.println("\n1. Пошук цифр у тексті:");
        System.out.println("Початковий текст: " + text);
        List<Integer> digits = extractDigitsFromText(text);
        System.out.println("Знайдені цифри: " + digits);
        System.out.println("\n2. Парсинг дробових чисел:");
        double temperature = Double.parseDouble("36.6");
        Double humidity = Double.valueOf("99.95");
        System.out.println("Double.parseDouble(\"36.6\") = " + temperature);
        System.out.println("Double.valueOf(\"99.95\") = " + humidity);
        System.out.println("\n3. Перевірка чисел:");
        double normalNumber = 36.6;
        double nanNumber = Double.NaN;
        double infiniteNumber = Double.POSITIVE_INFINITY;
        System.out.println("Число " + normalNumber + ":");
        System.out.println("isNaN: " + Double.isNaN(normalNumber));
        System.out.println("isInfinite: " + Double.isInfinite(normalNumber));
        System.out.println("\nЧисло NaN:");
        System.out.println("isNaN: " + Double.isNaN(nanNumber));
        System.out.println("isInfinite: " + Double.isInfinite(nanNumber));
        System.out.println("\nЧисло POSITIVE_INFINITY:");
        System.out.println("isNaN: " + Double.isNaN(infiniteNumber));
        System.out.println("isInfinite: " + Double.isInfinite(infiniteNumber));
    }
}

