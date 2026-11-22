package practice11;
import java.util.ArrayList;
public class task15 {
    public static void main(String[] args) {
        ArrayList<String> logs = new ArrayList<>(500);
        logs.add("Application started");
        logs.add("User logged in");
        logs.add("Database connected");
        logs.add("Request processed");
        logs.add("Application stopped");
        System.out.println("Кількість елементів: " + logs.size());
        logs.ensureCapacity(1000);
        System.out.println("\nПісля ensureCapacity(1000):");
        System.out.println("Кількість елементів: " + logs.size());
        logs.trimToSize();
        System.out.println("\nПісля trimToSize():");
        System.out.println("Кількість елементів: " + logs.size());
        System.out.println("\nСписок логів:");
        for (String log : logs) {
            System.out.println(log);
        }
    }
}
