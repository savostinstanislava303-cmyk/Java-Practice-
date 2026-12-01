package practice12Sp;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class task20 {
    public static void main(String[] args) {
        List<String> stations = new ArrayList<>(
                List.of(
                        "Вокзальна",
                        "Університет",
                        "Театральна",
                        "Хрещатик",
                        "Арсенальна"
                )
        );
        ListIterator<String> lit = stations.listIterator();
        System.out.println("Прямий маршрут поїзда:");
        while (lit.hasNext()) {
            String station = lit.next();
            System.out.println(
                    lit.previousIndex() + ". " + station
            );
        }
        System.out.println("\nЗворотний маршрут поїзда:");
        while (lit.hasPrevious()) {
            String station = lit.previous();
            System.out.println(
                    lit.nextIndex() + ". " + station
            );
        }
    }
}

