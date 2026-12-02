package practice12Sp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class task22 {
    public static int cleanWithIterator(List<Double> data) {
        Iterator<Double> it = data.iterator();
        int removed = 0;
        while (it.hasNext()) {
            Double v = it.next();

            if (v == null || Double.isNaN(v) || v < 0 || v > 100.0) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }
    public static int cleanWithRemoveIf(List<Double> data) {
        int oldSize = data.size();
        data.removeIf(v ->
                v == null || Double.isNaN(v) || v < 0 || v > 100.0
        );
        return oldSize - data.size();
    }
    public static double calculateAverage(List<Double> data) {
        double sum = 0;
        for (Double v : data) {
            sum += v;
        }
        return sum / data.size();
    }
    public static void main(String[] args) {
        List<Double> sensorReadings = new ArrayList<>(Arrays.asList(
                25.5, 40.0, Double.NaN, -5.0,
                75.5, 110.0, 60.0, 0.0,
                85.0, -10.0, 95.0, 50.0
        ));
        List<Double> iteratorData = new ArrayList<>(sensorReadings);
        List<Double> removeIfData = new ArrayList<>(sensorReadings);
        int removedIterator = cleanWithIterator(iteratorData);
        int removedRemoveIf = cleanWithRemoveIf(removeIfData);
        System.out.println("Original list: " + sensorReadings);
        System.out.println("Iterator result: " + iteratorData);
        System.out.println("Removed by Iterator: " + removedIterator);
        System.out.println("removeIf result: " + removeIfData);
        System.out.println("Removed by removeIf: " + removedRemoveIf);
        System.out.println("Results are identical: "
                + iteratorData.equals(removeIfData));
        System.out.println("Average: " + calculateAverage(iteratorData));
    }
}
