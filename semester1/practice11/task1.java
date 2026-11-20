package practice11;

import java.util.ArrayList;
public class task1 {
    public static void demonstrateWrapperTwins() {
        Byte byteObj = Byte.valueOf((byte) 10);
        Short shortObj = Short.valueOf((short) 100);
        Integer intObj = Integer.valueOf(1000);
        Long longObj = Long.valueOf(10000L);
        Float floatObj = Float.valueOf(10.5f);
        Double doubleObj = Double.valueOf(25.75);
        Character charObj = Character.valueOf('A');
        Boolean booleanObj = Boolean.valueOf(true);
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        System.out.println("Byte: " + byteObj +
                " | Клас: " + byteObj.getClass().getSimpleName());
        System.out.println("Short: " + shortObj +
                " | Клас: " + shortObj.getClass().getSimpleName());
        System.out.println("Integer: " + intObj +
                " | Клас: " + intObj.getClass().getSimpleName());
        System.out.println("Long: " + longObj +
                " | Клас: " + longObj.getClass().getSimpleName());
        System.out.println("Float: " + floatObj +
                " | Клас: " + floatObj.getClass().getSimpleName());
        System.out.println("Double: " + doubleObj +
                " | Клас: " + doubleObj.getClass().getSimpleName());
        System.out.println("Character: " + charObj +
                " | Клас: " + charObj.getClass().getSimpleName());
        System.out.println("Boolean: " + booleanObj +
                " | Клас: " + booleanObj.getClass().getSimpleName());
        System.out.println("\nСписок Integer: " + numbers);
    }
    public static void main(String[] args) {
        demonstrateWrapperTwins();
    }
}

