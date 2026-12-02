package practice11;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.ListIterator;

public class task32 {
    public static void main(String[] args) {
        ArrayList<String> logs = new ArrayList<>(
                List.of(
                        "INFO: Start",
                        "DEBUG: Init",
                        "ERROR: Timeout",
                        "DEBUG: Retry",
                        "INFO: Done"
                )
        );
        System.out.println("Початкові логи: " + logs);
        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            String log = it.next();
            if (log.startsWith("DEBUG:")) {
                it.remove();
            }
        }
        System.out.println("\nПісля видалення DEBUG: " + logs);
        ListIterator<String> listIt = logs.listIterator();
        System.out.println("\nОбхід вперед:");
        while (listIt.hasNext()) {
            System.out.println(listIt.next());
        }
        System.out.println("\nОбхід назад:");
        while (listIt.hasPrevious()) {
            String log = listIt.previous();
            if (log.startsWith("ERROR")) {
                listIt.set("CRITICAL ERROR: Timeout");
            }
            System.out.println(log);
        }
        System.out.println("\nОстаточний список: " + logs);
    }
}
