package practice12Sp;

import java.util.TreeSet;
public class task5 {
    public static void main(String[] args) {
        String text = "Java is fast, Java is safe! Collections: List, Set, and Iterator.";
        String cleanedText = text
                .replaceAll("[^a-zA-Zа-яА-ЯіІїЇєЄґҐ\\s]", "")
                .toLowerCase();
        String[] words = cleanedText.split("\\s+");
        TreeSet<String> uniqueWords = new TreeSet<>();
        for (String word : words) {
            uniqueWords.add(word);
        }
        int totalWords = words.length;
        int uniqueCount = uniqueWords.size();
        double diversity = (double) uniqueCount / totalWords * 100;
        System.out.println("Загальна кількість слів: " + totalWords);
        System.out.println("Кількість унікальних слів: " + uniqueCount);
        System.out.println("Перше слово за алфавітом: " + uniqueWords.first());
        System.out.println("Останнє слово за алфавітом: " + uniqueWords.last());
        System.out.printf("Лексичне різноманіття: %.2f%%\n", diversity);
        System.out.println("Унікальні слова: " + uniqueWords);
    }
}

