package practice12Sp;
import java.util.*;

public class task17 {
    public static void main(String[] args) {
        List<String> planetsList = new ArrayList<>();
         planetsList.add("Mercury");
        planetsList.add("Venus");
        planetsList.add("Earth");
        planetsList.add("Mars");
        planetsList.add("Jupiter");
        planetsList.add("Saturn");
        planetsList.add("Uranus");
        planetsList.add("Neptune");
        Set<String> planetsSet = new HashSet<>(planetsList);
          Set<String> linkedPlanetsSet = new LinkedHashSet<>(planetsList);
        Set<String> sortedPlanetsSet = new TreeSet<>(planetsList);
        printViaIterator(planetsList, "ArrayList");
        printViaIterator(planetsSet, "HashSet");
        printViaIterator(linkedPlanetsSet, "LinkedHashSet");
        printViaIterator(sortedPlanetsSet, "TreeSet");
    }
    public static <T> void printViaIterator(
            Iterable<T> collection, String title) {
        System.out.println("\n" + title + ":");
        Iterator<T> it = collection.iterator();
        int number = 1;
        while (it.hasNext()) {
            T element = it.next();
            System.out.println(number + ". " + element);
            number++;
        }
    }
}
