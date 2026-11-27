package practice12Sp;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;
public class task6 {
    public static boolean registerPromoCode(Set<String> activeCodes, String code) {
        if (activeCodes == null || code == null || code.isEmpty()) {
            return false;
        }
        String normalizedCode = code.toUpperCase();
        return activeCodes.add(normalizedCode);
    }
    public static void main(String[] args) {
        // Перевірка HashSet
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(null);
        System.out.println("HashSet після першого null: " + hashSet.size());
        hashSet.add(null);
        System.out.println("HashSet після другого null: " + hashSet.size());
        // Перевірка LinkedHashSet
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(null);
        System.out.println("LinkedHashSet після першого null: "
                + linkedHashSet.size());
        linkedHashSet.add(null);
        System.out.println("LinkedHashSet після другого null: "
                + linkedHashSet.size());
        //  Перевірка TreeSet
        TreeSet<String> treeSet = new TreeSet<>();
        try {
            treeSet.add(null);
        } catch (NullPointerException e) {
            System.out.println("TreeSet не підтримує null!");
        }
        //  Перевірка реєстрації промокодів
        Set<String> activeCodes = new HashSet<>();
        System.out.println("\nРеєстрація промокодів:");
        System.out.println(registerPromoCode(activeCodes, "sale2026"));
        System.out.println(registerPromoCode(activeCodes, "WELCOME"));
        System.out.println(registerPromoCode(activeCodes, "sale2026"));
        System.out.println(registerPromoCode(activeCodes, null));
        System.out.println(registerPromoCode(activeCodes, ""));
        System.out.println("Активні промокоди: " + activeCodes);
    }
}

