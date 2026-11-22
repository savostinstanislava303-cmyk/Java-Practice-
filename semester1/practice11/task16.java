package practice11;
import java.util.ArrayList;
import java.util.List;
public class task16 {
    public static void main(String[] args) {
        ArrayList<Integer> scores = new ArrayList<>(
                List.of(45, 88, 92, 59, 74, 100, 38, 65)
        );
        ArrayList<Integer> passedScores =
                extractPassedScores(scores, 60);
        int failedCount = scores.size() - passedScores.size();
        System.out.println("Початкова кількість оцінок: " + scores.size());
        System.out.println("Кількість зарахованих: " + passedScores.size());
        System.out.println("Кількість незарахованих: " + failedCount);
        System.out.println("Список зарахованих студентів: " + passedScores);
    }
    public static ArrayList<Integer> extractPassedScores(
            List<Integer> allScores, int minPassScore) {
        ArrayList<Integer> passedScores = new ArrayList<>();
        for (int i = 0; i < allScores.size(); i++) {
            int score = allScores.get(i);
            if (score >= minPassScore) {
                passedScores.add(score);
            }
        }
        return passedScores;
    }
}
