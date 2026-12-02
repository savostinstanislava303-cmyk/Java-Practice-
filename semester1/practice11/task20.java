package practice11;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class task20 {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>(
                List.of("Київ", "Львів", "Одеса", "Харків", "Дніпро")
        );
        Object[] objArray = cities.toArray();
        System.out.println("Масив Object:");
        System.out.println(Arrays.toString(objArray));
        String[] strArray = cities.toArray(new String[0]);
        System.out.println("\nМасив String:");
        System.out.println(Arrays.toString(strArray));
        ArrayList<String> newCities = new ArrayList<>(
                Arrays.asList(strArray)
        );
        System.out.println("\nНовий ArrayList:");
        System.out.println(newCities);
    }
}
