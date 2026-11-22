package practice10;

interface Rechargeable {
    void chargeToFull();
}
class Laptop implements Rechargeable {
    @Override
    public void chargeToFull() {
        System.out.println("Laptop повністю заряджений.");
    }
}
class ElectricScooter implements Rechargeable {
    @Override
    public void chargeToFull() {
        System.out.println("ElectricScooter повністю заряджений.");
    }
}
class SmartWatch implements Rechargeable {
    @Override
    public void chargeToFull() {
        System.out.println("SmartWatch повністю заряджений.");
    }
}
class DesktopMonitor {
}
class WiredPrinter {
}
public class task26 {
    public static int chargeAllPossible(Object[] items) {
        int chargedCount = 0;
        for (Object item : items) {
            if (item instanceof Rechargeable r) {
                r.chargeToFull();
                chargedCount++;
            }
        }
        return chargedCount;
    }
    public static void main(String[] args) {
        Object[] warehouse = {
                new Laptop(),
                new DesktopMonitor(),
                new ElectricScooter(),
                new WiredPrinter(),
                new SmartWatch()
        };
        int result = chargeAllPossible(warehouse);
        System.out.println("Кількість заряджених пристроїв: " + result);
    }
}

