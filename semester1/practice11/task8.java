package practice11;

public class task8 {
    public static void convertNumberSystems(int number) {
        System.out.println("Початкове десяткове число: " + number);
        String binary = Integer.toBinaryString(number);
        String octal = Integer.toOctalString(number);
        String hexadecimal = Integer.toHexString(number);
        System.out.println("Двійкова система: " + binary);
        System.out.println("Вісімкова система: " + octal);
        System.out.println("Шістнадцяткова система: " + hexadecimal);
    }
    public static void main(String[] args) {
        System.out.println("===== СИСТЕМИ ЧИСЛЕННЯ =====");
        convertNumberSystems(42);
        System.out.println("\n===== ПЕРЕТВОРЕННЯ РЯДКІВ =====");
        int binaryNumber = Integer.parseInt("101010", 2);
        System.out.println("Двійковий рядок 101010 у десятковій системі: "
                + binaryNumber);
        int hexadecimalNumber = Integer.parseInt("FF", 16);
        System.out.println("Шістнадцятковий рядок FF у десятковій системі: "
                + hexadecimalNumber);
    }
}
