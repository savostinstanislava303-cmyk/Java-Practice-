package practice11;
import java.util.ArrayList;
import java.util.List;
public class task23 {
    public static ArrayList<String> findCommon(
            List<String> listA, List<String> listB) {
        ArrayList<String> common = new ArrayList<>();
        for (String student : listA) {
            if (listB.contains(student)) {
                common.add(student);
            }
        }
        return common;
    }
    public static ArrayList<String> findOnlyJava(
            List<String> listA, List<String> listB) {
        ArrayList<String> onlyJava = new ArrayList<>(listA);
        onlyJava.removeAll(listB);
        return onlyJava;
    }
    public static void main(String[] args) {
        ArrayList<String> listA = new ArrayList<>(
                List.of("Олег", "Анна", "Максим", "Тетяна", "Дмитро")
        );
        ArrayList<String> listB = new ArrayList<>(
                List.of("Анна", "Дмитро", "Софія", "Олег")
        );
        System.out.println("Склали Java: " + listA);
        System.out.println("Склали БД: " + listB);
        ArrayList<String> common = findCommon(listA, listB);
        System.out.println("\nСклали обидва іспити: " + common);
        ArrayList<String> onlyJava = findOnlyJava(listA, listB);
        System.out.println("Склали лише Java: " + onlyJava);
    }
}

