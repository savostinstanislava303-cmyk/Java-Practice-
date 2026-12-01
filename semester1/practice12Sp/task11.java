package practice12Sp;
import java.util.HashSet;
import java.util.Set;
public class task11 {
  public static boolean hasAccess(Set<String> userPerms,
                                    Set<String> requiredPerms) {
        return userPerms.containsAll(requiredPerms);
    }
    public static Set<String> getMissingPermissions(
            Set<String> userPerms, Set<String> requiredPerms) {
        Set<String> missing = new HashSet<>(requiredPerms);
        missing.removeAll(userPerms);
        return missing;
    }
    public static void main(String[] args) {
        Set<String> userPermissions = new HashSet<>();
        userPermissions.add("READ");
        userPermissions.add("WRITE");
        userPermissions.add("EXPORT");
        Set<String> required1 = new HashSet<>();
        required1.add("READ");
        required1.add("WRITE");
        System.out.println("Сценарій 1: Повний доступ");
        System.out.println("Доступ: "
                + hasAccess(userPermissions, required1));
        System.out.println("Відсутні дозволи: "
                + getMissingPermissions(userPermissions, required1));
        Set<String> required2 = new HashSet<>();
        required2.add("READ");
        required2.add("EXPORT");
        required2.add("DELETE");
        System.out.println("\nСценарій 2: Часткова нестача прав");
        System.out.println("Доступ: "
                + hasAccess(userPermissions, required2));
        System.out.println("Відсутні дозволи: "
                + getMissingPermissions(userPermissions, required2));
        Set<String> required3 = new HashSet<>();
        System.out.println("\nСценарій 3: Порожня множина вимог");
        System.out.println("Доступ: "
                + hasAccess(userPermissions, required3));
        System.out.println("Відсутні дозволи: "
                + getMissingPermissions(userPermissions, required3));
    }
}

