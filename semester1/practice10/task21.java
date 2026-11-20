package practice10;

abstract class AbstractVehicle {
    private final String plateNumber;
    protected double mileageKm;
    public AbstractVehicle(String plateNumber, double mileageKm) {
        this.plateNumber = plateNumber;
        this.mileageKm = mileageKm;
    }
    public String getPlateNumber() {
        return plateNumber;
    }
    public double getMileageKm() {
        return mileageKm;
    }
}
interface CargoCarrier {
    double getMaxPayloadTons();
}
interface PassengerCarrier {
    int getSeatCount();
}
interface ElectricPowered {
    double getBatteryCapacityKwh();
}
class ElectricCityBus extends AbstractVehicle
        implements PassengerCarrier, ElectricPowered {
    private final int seatCount;
    private final double batteryCapacityKwh;
    public ElectricCityBus(String plateNumber, double mileageKm,
                           int seatCount, double batteryCapacityKwh) {
        super(plateNumber, mileageKm);
        this.seatCount = seatCount;
        this.batteryCapacityKwh = batteryCapacityKwh;
    }
    @Override
    public int getSeatCount() {
        return seatCount;
    }
    @Override
    public double getBatteryCapacityKwh() {
        return batteryCapacityKwh;
    }
}
class DieselDumpTruck extends AbstractVehicle
        implements CargoCarrier {
    private final double maxPayloadTons;
    public DieselDumpTruck(String plateNumber, double mileageKm,
                           double maxPayloadTons) {
        super(plateNumber, mileageKm);
        this.maxPayloadTons = maxPayloadTons;
    }
    @Override
    public double getMaxPayloadTons() {
        return maxPayloadTons;
    }
}
class CargoPassengerVan extends AbstractVehicle
        implements CargoCarrier, PassengerCarrier {
    private final double maxPayloadTons;
    private final int seatCount;
    public CargoPassengerVan(String plateNumber, double mileageKm,
                             double maxPayloadTons, int seatCount) {
        super(plateNumber, mileageKm);
        this.maxPayloadTons = maxPayloadTons;
        this.seatCount = seatCount;
    }
    @Override
    public double getMaxPayloadTons() {
        return maxPayloadTons;
    }
    @Override
    public int getSeatCount() {
        return seatCount;
    }
}
public class task21 {
    public static void main(String[] args) {
        ElectricCityBus bus =
                new ElectricCityBus("AA1234BB", 15000, 40, 250);
        DieselDumpTruck truck =
                new DieselDumpTruck("BC5678CD", 25000, 15);
        CargoPassengerVan van =
                new CargoPassengerVan("KA9876AB", 10000, 2, 8);
        System.out.println("Електричний автобус:");
        System.out.println("Номер: " + bus.getPlateNumber());
        System.out.println("Пробіг: " + bus.getMileageKm());
        System.out.println("Місць: " + bus.getSeatCount());
        System.out.println("Батарея: " + bus.getBatteryCapacityKwh());
        System.out.println("\nДизельний самоскид:");
        System.out.println("Номер: " + truck.getPlateNumber());
        System.out.println("Пробіг: " + truck.getMileageKm());
        System.out.println("Вантажопідйомність: " + truck.getMaxPayloadTons());
        System.out.println("\nВантажопасажирський фургон:");
        System.out.println("Номер: " + van.getPlateNumber());
        System.out.println("Пробіг: " + van.getMileageKm());
        System.out.println("Вантажопідйомність: " + van.getMaxPayloadTons());
        System.out.println("Місць: " + van.getSeatCount());
    }
}

