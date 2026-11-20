package practice11;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.ConcurrentModificationException;
public class homerwork3 {
    public static void demonstrateFailFastCrash(List<String> logs) {
        System.out.println("\n[1. ДЕМОНСТРАЦІЯ ПАСТКИ FAIL-FAST У ЦИКЛІ FOR-EACH]:");
        System.out.println("  ❌ Спроба викликати logs.remove() всередині for-each...");
        try {
            for (String log : logs) {
                if (log != null && log.contains("CORRUPTED")) {
                    logs.remove(log);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("  ⚡ Перехоплено ConcurrentModificationException!");
            System.out.println("  Причина: пряма зміна списку порушила expectedModCount ітератора.");
            System.out.println("  Внутрішня причина: modCount != expectedModCount.");
        }
    }
    public static int purgeLogsByKeywordSafely(List<String> logs, String keyword) {
        int removedCount = 0;
        Iterator<String> it = logs.iterator();
        while (it.hasNext()) {
            String log = it.next();
            if (log == null || log.trim().isEmpty() || log.contains(keyword)) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }
    public static void enrichCriticalLogsWithListIterator(List<String> logs) {
        ListIterator<String> listIt = logs.listIterator();
        while (listIt.hasNext()) {
            String log = listIt.next();
            String trimmed = log.trim();
            listIt.set(trimmed);
            if (trimmed.startsWith("ERROR:")) {
                listIt.add("[ALERT-TRIGGERED]");
            }
        }
    }
    public static List<String> collectReverseOrder(List<String> logs) {
        List<String> reversedLogs = new ArrayList<>();
        ListIterator<String> listIt = logs.listIterator(logs.size());
        while (listIt.hasPrevious()) {
            reversedLogs.add(listIt.previous());
        }
        return reversedLogs;
    }
    public static void main(String[] args) {
        System.out.println("================ ІЄРАРХІЯ LIST ТА БЕЗПЕЧНИЙ ITERATOR ================");
        List<String> rawLogs = new ArrayList<>();
        rawLogs.add("INFO: Auth OK");
        rawLogs.add("CORRUPTED_PACKET_01");
        rawLogs.add("  ERROR: DB Timeout  ");
        rawLogs.add("DEBUG: Ping");
        rawLogs.add("CORRUPTED_PACKET_02");
        rawLogs.add(null);
        rawLogs.add("ERROR: Disk Full");
        rawLogs.add("INFO: Logout");
        System.out.println("Початковий потік логів (8 записів):");
        System.out.println("  " + rawLogs);
        List<String> demoLogs = new ArrayList<>(rawLogs);
        demonstrateFailFastCrash(demoLogs);
        List<String> arrayLogs = new ArrayList<>(rawLogs);
        List<String> linkedLogs = new LinkedList<>(rawLogs);
        System.out.println("\n[2. ПОЛІМОРФНА ОБРОБКА ARRAYLIST<STRING> ЧЕРЕЗ ITERATOR]:");
        int removedArray = purgeLogsByKeywordSafely(arrayLogs, "CORRUPTED");
        System.out.println("  -> Безпечно видалено пошкоджених/null записів через it.remove(): "
                + removedArray + " шт.");
        System.out.println("  -> Залишилося чистих логів: " + arrayLogs);
        enrichCriticalLogsWithListIterator(arrayLogs);
        System.out.println("  -> Модифікація через ListIterator (set + add після ERROR):");
        System.out.println("     " + arrayLogs);
        System.out.println("\n[3. ПОЛІМОРФНА ОБРОБКА LINKEDLIST<STRING> ТИМИ САМИМИ МЕТОДАМИ]:");
        System.out.println("  -> Передано LinkedList у ті самі методи List<String>...");
        int removedLinked = purgeLogsByKeywordSafely(linkedLogs, "CORRUPTED");
        enrichCriticalLogsWithListIterator(linkedLogs);
        System.out.println("  -> Результат LinkedList повністю збігається з ArrayList: "
                + arrayLogs.equals(linkedLogs)
                + " (Розмір: " + linkedLogs.size() + ")");
        List<String> reverseLogs = collectReverseOrder(arrayLogs);
        System.out.println("  -> Зворотний обхід через ListIterator (hasPrevious / previous):");
        System.out.println("     " + reverseLogs);
        System.out.println("=====================================================================");
    }
}

