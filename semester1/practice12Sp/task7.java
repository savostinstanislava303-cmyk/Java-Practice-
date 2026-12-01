package practice12Sp;
import java.util.TreeSet;
public class task7 {
    public static void main (String[] args){
        TreeSet<Double> temperatures = new TreeSet<>();
        temperatures.add(-4.5);
        temperatures.add(0.0);
        temperatures.add(12.3);
        temperatures.add(18.7);
        temperatures.add(22.1);
        temperatures.add(25.0);
        temperatures.add(31.4);
        temperatures.add(36.6);
        temperatures.add(40.2);
        temperatures.add(15.5);
        System.out.println("Всі температури: "+temperatures);
        System.out.println("МІнімальна температура: "+temperatures.first());
        System.out.println("Максимальна температура: "+temperatures.last());
        System.out.println("Нижче 20°С :"+temperatures.headSet(20.0));
        System.out.println("Комфортний діапазон: "+temperatures.subSet(15.0, 32.0));
        System.out.println("найближчі сусідні виміри зверху до 20.0°С :"+temperatures.ceiling(20.0));
        System.out.println("найближчі сусідні виміри знизу до 20.0°С :"+temperatures.floor(20.0));

    }
}
