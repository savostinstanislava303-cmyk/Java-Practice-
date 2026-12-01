package practice12Sp;
import java.util.HashSet;
import java.util.Set;

public class task10 {
    public static double jaccardSimilarity(Set<String> candidate,
                                           Set<String> vacancy) {
        if (candidate.isEmpty() && vacancy.isEmpty()) {
            return 1.0;
        }
        Set<String> intersection = new HashSet<>(candidate);
        intersection.retainAll(vacancy);
        Set<String> union = new HashSet<>(candidate);
        union.addAll(vacancy);
        // Обчислення коефіцієнта Жаккара
        return (double) intersection.size() / union.size();
    }
    public static Set<String> missingSkills(Set<String> candidate,
                                            Set<String> vacancy) {
        Set<String> missing = new HashSet<>(vacancy);
        missing.removeAll(candidate);
        return missing;
    }
    public static void main(String[] args) {
        Set<String> vacancy = new HashSet<>();
        vacancy.add("Java");
        vacancy.add("SQL");
        vacancy.add("Git");
        vacancy.add("Docker");
        vacancy.add("Spring");
        Set<String> candidate1 = new HashSet<>();
        candidate1.add("Java");
        candidate1.add("SQL");
        candidate1.add("Git");
        candidate1.add("Python");
        Set<String> candidate2 = new HashSet<>();
        candidate2.add("Java");
        candidate2.add("Docker");
        candidate2.add("Spring");
        Set<String> candidate3 = new HashSet<>();
        candidate3.add("SQL");
        candidate3.add("Git");
        candidate3.add("Docker");
        candidate3.add("Python");
        double similarity1 = jaccardSimilarity(candidate1, vacancy);
        double similarity2 = jaccardSimilarity(candidate2, vacancy);
        double similarity3 = jaccardSimilarity(candidate3, vacancy);
        System.out.println("Вимоги вакансії: " + vacancy);
        System.out.println("\nКандидат 1:");
        System.out.printf("Схожість: %.2f%%%n", similarity1 * 100);
        System.out.println("Не вистачає навичок: "
                + missingSkills(candidate1, vacancy));
        System.out.println("\nКандидат 2:");
        System.out.printf("Схожість: %.2f%%%n", similarity2 * 100);
        System.out.println("Не вистачає навичок: "
                + missingSkills(candidate2, vacancy));
        System.out.println("\nКандидат 3:");
        System.out.printf("Схожість: %.2f%%%n", similarity3 * 100);
        System.out.println("Не вистачає навичок: "
                + missingSkills(candidate3, vacancy));
    }
}

