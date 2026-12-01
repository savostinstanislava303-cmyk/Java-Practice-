package practice12Sp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class task8 {
    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        Set<Integer> hashSet = new HashSet<>();
        for(int i =0; i<100000; i++){
            arrayList.add(i);
            hashSet.add(i);
        }
         int queries = 10_000;
        long startArrayList = System.nanoTime();
        for (int i = 90_000; i < 100_000; i++) {
            arrayList.contains(i);
        }
        long endArrayList = System.nanoTime();
        long startHashSet = System.nanoTime();
        for (int i = 90_000; i < 100_000; i++) {
            hashSet.contains(i);
        }
        long endHashSet = System.nanoTime();
        double arrayListTime =
                (endArrayList - startArrayList) / 1_000_000.0;
        double hashSetTime =
                (endHashSet - startHashSet) / 1_000_000.0;
        double speedup = arrayListTime / hashSetTime;
        System.out.println("Кількість елементів: " + arrayList.size());
        System.out.println("Кількість запитів: " + queries);
        System.out.println("Час пошуку ArrayList: "
                + arrayListTime + " мс");
        System.out.println("Час пошуку HashSet: "
                + hashSetTime + " мс");
        System.out.println("HashSet швидший у "
                + speedup + " разів");
    }
}

