package practice12Sp;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
public class task3 {
    public static List<String> deduplicatePreserveOrder(List<String> input) {
        LinkedHashSet<String> uniqueLogs = new LinkedHashSet<>(input);
        return new ArrayList<>(uniqueLogs);
    }
    public static void main(String[] args) {
        List<String> rawLogs = new ArrayList<>(List.of(
                "192.168.1.10",
                "192.168.1.15",
                "10.0.0.1",
                "192.168.1.10",
                "172.16.0.5",
                "10.0.0.2",
                "192.168.1.15",
                "192.168.1.20",
                "172.16.0.5",
                "10.0.0.1",
                "192.168.1.10",
                "192.168.1.30"
        ));
        List<String> uniqueLogs = deduplicatePreserveOrder(rawLogs);
        int before = rawLogs.size();
        int after = uniqueLogs.size();
        int duplicates = before - after;
        System.out.println("До очищення: " + before);
        System.out.println("Після очищення: " + after);
        System.out.println("Відкинуто дублікатів: " + duplicates);
        System.out.println("Початковий список: " + rawLogs);
        System.out.println("Список без дублікатів: " + uniqueLogs);
    }
}
