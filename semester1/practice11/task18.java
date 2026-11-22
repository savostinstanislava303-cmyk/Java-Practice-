package practice11;
 import java.util.ArrayList;
import java.util.List;
public class task18 {
    public static void main(String[] args) {
        ArrayList<String> langs = new ArrayList<>(List.of("Java", "Python", "C++", "Java", "Kotlin", "Java"));
         System.out.println("Чи є Kotlin?"+ langs.contains("Kotlin"));
          System.out.println("Чи є Rust?"+ langs.contains("Rust"));
          System.out.println("Перший Індекс JAVA"+ langs.indexOf("Java"));
          System.out.println("Останній Індекс JAVA"+ langs.lastIndexOf("Java"));
          System.out.println(
                "Кількість входжень Java: " + countOccurrences(langs, "Java")
        );
    }
      public static int countOccurrences(List<String> list, String target) {
        int count = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) {
                count++;
            }
        }
        return count;
    }
}