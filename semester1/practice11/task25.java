package practice11;
import java.util.ArrayList;
import java.util.List;
public class task25 {
    public static void demonstrateTypeInference() {
        List<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        var list2 = new ArrayList<Integer>();
        list2.add(100);
        list2.add(200);
        list2.add(300);
        var names = new ArrayList<String>(List.of("Анна", "Богдан"));
        names.add("Олена");
        names.add("Максим");
        System.out.println("list1: " + list1);
        System.out.println("list2: " + list2);
        System.out.println("names: " + names);
        System.out.println("Усі списки мають правильні типи даних.");
    }
    public static void main(String[] args) {
        demonstrateTypeInference();
    }
}
