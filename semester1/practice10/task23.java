package practice10;

abstract class AbstractLabDevice {
    private final String inventoryCode;
    public AbstractLabDevice(String inventoryCode) {
        this.inventoryCode = inventoryCode;
    }
    public String getInventoryCode() {
        return inventoryCode;
    }
    public abstract void performMeasurement();
}
interface Calibratable {
    void calibrate(double referenceValue);
}
interface SelfDiagnostic {
    boolean runSelfCheck();
}
class ElectronicScale extends AbstractLabDevice
        implements Calibratable, SelfDiagnostic {
    private double calibrationValue;
    public ElectronicScale(String inventoryCode) {
        super(inventoryCode);
    }
    @Override
    public void performMeasurement() {
        System.out.println("Електронні ваги вимірюють масу.");
    }
    @Override
    public void calibrate(double referenceValue) {
        calibrationValue = referenceValue;
        System.out.println("Ваги відкалібровано. Еталонне значення: "
                + calibrationValue);
    }
    @Override
    public boolean runSelfCheck() {
        System.out.println("Виконується самодіагностика електронних ваг.");
        return true;
    }
}
class GlassThermometer extends AbstractLabDevice {
    public GlassThermometer(String inventoryCode) {
        super(inventoryCode);
    }
    @Override
    public void performMeasurement() {
        System.out.println("Скляний термометр вимірює температуру.");
    }
}
public class task23 {
    public static void main(String[] args) {
        System.out.println("===== ЛАБОРАТОРНІ ПРИЛАДИ =====");
        ElectronicScale scale = new ElectronicScale("SCALE-001");
        System.out.println("\nЕлектронні ваги:");
        System.out.println("Інвентарний код: " + scale.getInventoryCode());
        scale.performMeasurement();
        scale.calibrate(100.0);
        boolean scaleStatus = scale.runSelfCheck();
        System.out.println("Результат самодіагностики: " + scaleStatus);
        GlassThermometer thermometer =
                new GlassThermometer("THERMO-001");
        System.out.println("\nСкляний термометр:");
        System.out.println("Інвентарний код: "
                + thermometer.getInventoryCode());
        thermometer.performMeasurement();
    }
}

