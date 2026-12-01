package practice12Sp;
import java.util.HashSet;
import java.util.Set;
public class task9 {
     public static <T> Set<T> union(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.addAll(b);
        return result;
    }
    public static <T> Set<T> intersection(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.retainAll(b);
        return result;
    }
    public static <T> Set<T> difference(Set<T> a, Set<T> b) {
        Set<T> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }
    public static <T> Set<T> symmetricDifference(Set<T> a, Set<T> b) {
        Set<T> result = union(a, b);
        Set<T> common = intersection(a, b);
        result.removeAll(common);
        return result;
    }
    public static void main(String[] args) {
        Set<Integer> a = new HashSet<>();
        Set<Integer> b = new HashSet<>();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.add(5);
        b.add(4);
        b.add(5);
        b.add(6);
        b.add(7);
        b.add(8);
        System.out.println("Початкова множина A: " + a);
        System.out.println("Початкова множина B: " + b);
        System.out.println("Об'єднання A ∪ B: " + union(a, b));
        System.out.println("Перетин A ∩ B: " + intersection(a, b));
        System.out.println("Різниця A \\ B: " + difference(a, b));
        System.out.println("Симетрична різниця A △ B: "
                + symmetricDifference(a, b));
        System.out.println("Після операцій:");
        System.out.println("Множина A: " + a);
        System.out.println("Множина B: " + b);
    }
}
