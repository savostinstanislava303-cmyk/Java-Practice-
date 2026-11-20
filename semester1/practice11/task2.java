package practice11;
import java.util.ArrayList;
import java.util.List;

public class task2 {
    public static void showCompilerUnderTheHood(){
          System.out.println("===== AUTOBOXING ТА UNBOXING =====");
        System.out.println("\n1. Неявний код:");
         int a = 42;
         Integer boxed = a;
         List<Integer>list = new ArrayList<>();
        list.add(100);
        int unboxed = list.get(0);
          System.out.println("Integer boxed = " + boxed);
        System.out.println("int unboxed = " + unboxed);
        System.out.println("\n2. Явний код:");
        int b = 42;
       Integer explicitlyBoxed = Integer.valueOf(b);
       List<Integer> explicitList = new ArrayList<>();
       explicitList.add(Integer.valueOf(100));
        int explicitlyUnboxed = explicitList.get(0).intValue();
        System.out.println("Integer explicitlyBoxed = " + explicitlyBoxed);
        System.out.println("int explicitlyUnboxed = " + explicitlyUnboxed);
        System.out.println("\n3. Тип Double:");
        double doubleValue = 3.14;
        Double boxedDouble = doubleValue;
        double unboxedDouble = boxedDouble;
        Double explicitDouble = Double.valueOf(3.14);
        double explicitUnboxedDouble = explicitDouble.doubleValue();
        System.out.println("Неявне пакування: " + boxedDouble);
        System.out.println("Неявне розпакування: " + unboxedDouble);
        System.out.println("Явне пакування: " + explicitDouble);
        System.out.println("Явне розпакування: " + explicitUnboxedDouble);
        System.out.println("\n4. Тип Boolean:");
        boolean booleanValue = true;
        Boolean boxedBoolean = booleanValue;
        boolean unboxedBoolean = boxedBoolean;
        Boolean explicitBoolean = Boolean.valueOf(true);
        boolean explicitUnboxedBoolean = explicitBoolean.booleanValue();
        System.out.println("Неявне пакування: " + boxedBoolean);
        System.out.println("Неявне розпакування: " + unboxedBoolean);
        System.out.println("Явне пакування: " + explicitBoolean);
        System.out.println("Явне розпакування: " + explicitUnboxedBoolean);
        System.out.println("\n=================================");
    }
    public static void main(String[] args) {
        showCompilerUnderTheHood();
    }
}

